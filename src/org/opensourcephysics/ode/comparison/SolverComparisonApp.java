/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import org.opensourcephysics.controls.OSPControl;
import org.opensourcephysics.display.OSPRuntime;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.util.List;
import java.util.Map;

/**
 * GUI application for running solver comparisons from JSON configuration files.
 * Allows users to select a JSON config file and view comparison results.
 */
public class SolverComparisonApp {

  private TestConfig currentConfig;
  private Map<String, List<ComparisonResult>> lastResults;
  private OSPControl control;

  /**
   * Set the control panel reference
   */
  public void setControl(OSPControl control) {
    this.control = control;
  }

  /**
   * Choose and load a JSON configuration file
   */
  public void chooseConfig() {
    JFileChooser chooser = OSPRuntime.getChooser();

    // Add JSON file filter
    FileNameExtensionFilter jsonFilter = new FileNameExtensionFilter(
            "JSON Configuration Files (*.json)", "json");
    chooser.setFileFilter(jsonFilter);
    chooser.setDialogTitle("Select Solver Configuration File");

    if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
      OSPRuntime.chooserDir = chooser.getCurrentDirectory().toString();
      String fileName = chooser.getSelectedFile().getAbsolutePath();

      try {
        // Load and parse configuration
        currentConfig = ConfigParser.parse(fileName);
        ConfigParser.validate(currentConfig);

        // Build configuration message
        StringBuilder msg = new StringBuilder();
        msg.append("\nLoading configuration from: ").append(fileName).append("\n");
        msg.append("Loaded configuration: ").append(currentConfig).append("\n");
        msg.append("  Solvers: ").append(currentConfig.getSolvers().size()).append("\n\n");
        msg.append("=== Configuration Loaded ===\n");
        msg.append("File: ").append(fileName).append("\n");
        msg.append(currentConfig).append("\n\n");
        msg.append("Solvers:\n");
        for (SolverConfig solver : currentConfig.getSolvers()) {
          msg.append("  - ").append(solver.getName());
          if (solver.getDescription() != null) {
            msg.append(" (").append(solver.getDescription()).append(")");
          }
          msg.append("\n");
        }
        msg.append("\n");

        // Display in both console and GUI
        System.out.println(msg.toString());
        if (control != null) {
          control.clearMessages();
          control.println(msg.toString());
        }

        JOptionPane.showMessageDialog(null,
                "Configuration loaded successfully!\n" +
                        "Solvers: " + currentConfig.getSolvers().size() + "\n" +
                        "Time range: [" + currentConfig.getTStart() + ", " + currentConfig.getTEnd() + "]\n\n" +
                        "Click 'Run Comparison' to start.",
                "Configuration Loaded",
                JOptionPane.INFORMATION_MESSAGE);

      } catch (Exception e) {
        System.err.println("Failed to load configuration: " + e.getMessage());
        e.printStackTrace();

        JOptionPane.showMessageDialog(null,
                "Error loading configuration:\n" + e.getMessage(),
                "Configuration Error",
                JOptionPane.ERROR_MESSAGE);
      }

      OSPRuntime.chooserDir = chooser.getCurrentDirectory().toString();
    }
  }

  /**
   * Run the comparison with the loaded configuration
   */
  public void runComparison() {
    if (currentConfig == null) {
      JOptionPane.showMessageDialog(null,
              "Please load a configuration file first.\nClick 'Choose Config' to select a JSON file.",
              "No Configuration",
              JOptionPane.WARNING_MESSAGE);
      return;
    }

    try {
      System.out.println("\n" + "=".repeat(60));
      System.out.println("STARTING SOLVER COMPARISON");
      System.out.println("=".repeat(60) + "\n");

      // Run the comparison
      SolverComparison comparison = new SolverComparison(currentConfig);
      lastResults = comparison.runComparison();

      // Display summary
      displayResults();

    } catch (Exception e) {
      System.err.println("Error during comparison: " + e.getMessage());
      e.printStackTrace();

      JOptionPane.showMessageDialog(null,
              "Error running comparison:\n" + e.getMessage(),
              "Comparison Error",
              JOptionPane.ERROR_MESSAGE);
    }
  }

  /**
   * Display comparison results
   */
  private void displayResults() {
    if (lastResults == null || lastResults.isEmpty()) {
      JOptionPane.showMessageDialog(null,
              "No results to display.",
              "No Results",
              JOptionPane.INFORMATION_MESSAGE);
      return;
    }

    StringBuilder summary = new StringBuilder();
    summary.append("=== COMPARISON RESULTS ===\n\n");

    for (Map.Entry<String, List<ComparisonResult>> entry : lastResults.entrySet()) {
      String solverName = entry.getKey();
      List<ComparisonResult> results = entry.getValue();

      if (results.isEmpty()) {
        summary.append(solverName).append(": No data\n");
        continue;
      }

      // Calculate statistics for absolute and relative errors
      double maxAbsError = 0;
      double minAbsError = Double.MAX_VALUE;
      double sumAbsError = 0;

      double maxRelError = 0;
      double minRelError = Double.MAX_VALUE;
      double sumRelError = 0;
      int relErrorCount = 0; // Count non-NaN relative errors

      int count = results.size();

      for (ComparisonResult result : results) {
        // Absolute error
        double absError = Math.abs(result.getAbsoluteError());
        maxAbsError = Math.max(maxAbsError, absError);
        minAbsError = Math.min(minAbsError, absError);
        sumAbsError += absError;

        // Relative error (skip NaN values)
        double relError = Math.abs(result.getRelativeError());
        if (!Double.isNaN(relError) && !Double.isInfinite(relError)) {
          maxRelError = Math.max(maxRelError, relError);
          minRelError = Math.min(minRelError, relError);
          sumRelError += relError;
          relErrorCount++;
        }
      }

      double avgAbsError = sumAbsError / count;
      double avgRelError = relErrorCount > 0 ? sumRelError / relErrorCount : Double.NaN;

      summary.append(String.format("%s:\n", solverName));
      summary.append(String.format("  Steps: %d\n", count));
      summary.append(String.format("  Absolute Error   Max: %.6e   Avg: %.6e   Min: %.6e\n",
                                    maxAbsError, avgAbsError, minAbsError));

      if (relErrorCount > 0) {
        summary.append(String.format("  Relative Error   Max: %.6e   Avg: %.6e   Min: %.6e\n\n",
                                      maxRelError, avgRelError, minRelError));
      } else {
        summary.append("  Relative Error   (not available)\n\n");
      }
    }

    System.out.println("\n" + summary.toString());

    JOptionPane.showMessageDialog(null,
            summary.toString(),
            "Comparison Complete",
            JOptionPane.INFORMATION_MESSAGE);
  }

  /**
   * Show information about the current configuration
   */
  public void showInfo() {
    if (currentConfig == null) {
      JOptionPane.showMessageDialog(null,
              "No configuration loaded.\nClick 'Choose Config' to select a JSON file.",
              "No Configuration",
              JOptionPane.INFORMATION_MESSAGE);
      return;
    }

    StringBuilder info = new StringBuilder();
    info.append("=== Current Configuration ===\n\n");
    info.append(String.format("Time Range: [%.2f, %.2f]\n", currentConfig.getTStart(), currentConfig.getTEnd()));
    info.append(String.format("Step Size: %.6f\n", currentConfig.getStepSize()));
    info.append(String.format("Tolerance: %.2e\n\n", currentConfig.getTolerance()));
    info.append(String.format("Solvers (%d):\n", currentConfig.getSolvers().size()));

    for (SolverConfig solver : currentConfig.getSolvers()) {
      info.append(String.format("\n• %s\n", solver.getName()));
      info.append(String.format("  Location: %s\n", solver.getLocation()));
      if (solver.getDescription() != null) {
        info.append(String.format("  Description: %s\n", solver.getDescription()));
      }
      if (solver.getSource() != null) {
        info.append(String.format("  Source: %s\n", solver.getSource()));
      }
    }

    System.out.println("\n" + info.toString());

    JOptionPane.showMessageDialog(null,
            info.toString(),
            "Configuration Info",
            JOptionPane.INFORMATION_MESSAGE);
  }

  /**
   * Main entry point
   */
  public static void main(String[] args) {
    SolverComparisonApp app = new SolverComparisonApp();

    System.out.println("=".repeat(60));
    System.out.println("ODE SOLVER COMPARISON TOOL");
    System.out.println("JSON Configuration-Based Solver Testing");
    System.out.println("=".repeat(60));
    System.out.println("\nInstructions:");
    System.out.println("1. Click 'Choose Config' to select a JSON configuration file");
    System.out.println("2. Click 'Run Comparison' to test the configured solvers");
    System.out.println("3. Click 'Show Info' to view current configuration");
    System.out.println();

    // Create OSP control panel with buttons
    OSPControl control = OSPControl.createApp(app);
    app.setControl(control);  // Give the app access to the control panel
    control.addButton("chooseConfig", "Choose Config");
    control.addButton("runComparison", "Run Comparison");
    control.addButton("showInfo", "Show Info");

    // Set larger control panel size to show instructions
    control.getMainFrame().setSize(400, 500);

    // Display instructions in the control panel
    String message =
      "============================================================\n" +
      "ODE SOLVER COMPARISON TOOL\n" +
      "JSON Configuration-Based Solver Testing\n" +
      "============================================================\n\n" +
      "Instructions:\n" +
      "1. Click 'Choose Config' to select a JSON configuration file\n" +
      "2. Click 'Run Comparison' to test the configured solvers\n" +
      "3. Click 'Show Info' to view current configuration\n";

    control.println(message);
  }
}

/*
 * Open Source Physics software is free software; you can redistribute
 * it and/or modify it under the terms of the GNU General Public License (GPL) as
 * published by the Free Software Foundation; either version 2 of the License,
 * or(at your option) any later version.

 * Code that uses any portion of the code in the org.opensourcephysics package
 * or any subpackage (subdirectory) of this package must must also be be released
 * under the GNU GPL license.
 *
 * This software is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston MA 02111-1307 USA
 * or view the license online at http://www.gnu.org/copyleft/gpl.html
 *
 * Copyright (c) 2007  The Open Source Physics project
 *                     http://www.opensourcephysics.org
 */
