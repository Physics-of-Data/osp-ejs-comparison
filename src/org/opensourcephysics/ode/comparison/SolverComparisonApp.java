/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import org.opensourcephysics.controls.Calculation;
import org.opensourcephysics.controls.Control;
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
public class SolverComparisonApp implements Calculation {

  private TestConfig currentConfig;
  private String configFileName;
  private String runStatus;
  private Map<String, List<ComparisonResult>> lastResults;
  private OSPControl control;

  /**
   * Set the control panel reference (required by Calculation interface)
   */
  @Override
  public void setControl(Control control) {
    this.control = (OSPControl) control;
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

        // Extract and store just the filename (without path)
        configFileName = new java.io.File(fileName).getName();

        // Update the control panel to show the config name and solver count
        if (control != null) {
          // Update read-only fields (these are programmatically controlled)
          control.setValue("Config Name", configFileName);
          control.setValue("Solver Count", String.valueOf(currentConfig.getSolvers().size()));
          control.setValue("Run Status", "false");

          // Update editable parameters from the loaded config
          control.setValue("Start Time", currentConfig.getTStart());
          control.setValue("End Time", currentConfig.getTEnd());
          control.setValue("Step Size", currentConfig.getStepSize());
          control.setValue("Tolerance", currentConfig.getTolerance());
          // SPD keeps its current value (not stored in JSON)
        }
        runStatus = "false";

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

      // Read current parameter values from the control panel
      double startTime = control.getDouble("Start Time");
      double endTime = control.getDouble("End Time");
      double stepSize = control.getDouble("Step Size");
      double tolerance = control.getDouble("Tolerance");
      int spd = control.getInt("SPD");

      // Create a modified config with the current parameter values
      TestConfig modifiedConfig = new TestConfig();
      modifiedConfig.setSolvers(currentConfig.getSolvers());  // Keep the solvers from JSON
      modifiedConfig.setTStart(startTime);
      modifiedConfig.setTEnd(endTime);
      modifiedConfig.setStepSize(stepSize);
      modifiedConfig.setTolerance(tolerance);

      // Display the parameters being used
      System.out.println("Using parameters:");
      System.out.println("  Start Time: " + startTime);
      System.out.println("  End Time: " + endTime);
      System.out.println("  Step Size: " + stepSize);
      System.out.println("  Tolerance: " + tolerance);
      System.out.println("  SPD: " + spd);
      System.out.println();

      // Run the comparison with modified parameters
      SolverComparison comparison = new SolverComparison(modifiedConfig);
      lastResults = comparison.runComparison();

      // Check if results are valid
      if (lastResults == null || lastResults.isEmpty()) {
        runStatus = "error";
        if (control != null) {
          control.setValue("Run Status", "error");
        }
      } else {
        // Check if all results are empty (all solvers failed)
        boolean allEmpty = true;
        for (List<ComparisonResult> results : lastResults.values()) {
          if (results != null && !results.isEmpty()) {
            allEmpty = false;
            break;
          }
        }

        if (allEmpty) {
          runStatus = "error";
          if (control != null) {
            control.setValue("Run Status", "error");
          }
        } else {
          // At least some solvers produced results
          runStatus = "true";
          if (control != null) {
            control.setValue("Run Status", "true");
          }
        }
      }

      // Display summary
      displayResults();

    } catch (Exception e) {
      System.err.println("Error during comparison: " + e.getMessage());
      e.printStackTrace();

      // Update status to error
      runStatus = "error";
      if (control != null) {
        control.setValue("Run Status", "error");
      }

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
              "No results to display.\n\nNo solvers were tested or configuration not loaded.",
              "No Results",
              JOptionPane.WARNING_MESSAGE);
      return;
    }

    StringBuilder summary = new StringBuilder();
    summary.append("=== COMPARISON RESULTS ===\n\n");

    // Display the configuration parameters used
    if (control != null) {
      summary.append(String.format("Configuration: t=[%.2f, %.2f], step=%.6f, tol=%.2e\n\n",
              control.getDouble("Start Time"),
              control.getDouble("End Time"),
              control.getDouble("Step Size"),
              control.getDouble("Tolerance")));
    }

    // Count successful vs failed solvers
    int successCount = 0;
    int failedCount = 0;
    for (Map.Entry<String, List<ComparisonResult>> entry : lastResults.entrySet()) {
      if (entry.getKey().contains("[FAILED]") || entry.getValue().isEmpty()) {
        failedCount++;
      } else {
        successCount++;
      }
    }

    // Display summary
    summary.append(String.format("Solvers tested: %d\n", lastResults.size()));
    summary.append(String.format("  ✓ Successful: %d\n", successCount));
    if (failedCount > 0) {
      summary.append(String.format("  ✗ Failed: %d\n", failedCount));
    }
    summary.append("\n");

    // Separate successful and failed solvers
    StringBuilder successResults = new StringBuilder();
    StringBuilder failedResults = new StringBuilder();

    for (Map.Entry<String, List<ComparisonResult>> entry : lastResults.entrySet()) {
      String solverName = entry.getKey();
      List<ComparisonResult> results = entry.getValue();

      if (solverName.contains("[FAILED]") || results.isEmpty()) {
        // Failed solver
        String cleanName = solverName.replace(" [FAILED]", "");
        failedResults.append("  ✗ ").append(cleanName).append(" - Failed to load or execute\n");
        continue;
      }

      // Successful solver - calculate statistics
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

      successResults.append(String.format("%s:\n", solverName));
      successResults.append(String.format("  Steps: %d\n", count));
      successResults.append(String.format("  Absolute Error   Max: %.6e   Avg: %.6e   Min: %.6e\n",
                                    maxAbsError, avgAbsError, minAbsError));

      if (relErrorCount > 0) {
        successResults.append(String.format("  Relative Error   Max: %.6e   Avg: %.6e   Min: %.6e\n\n",
                                      maxRelError, avgRelError, minRelError));
      } else {
        successResults.append("  Relative Error   (not available)\n\n");
      }
    }

    // Append successful results
    if (successCount > 0) {
      summary.append("SUCCESSFUL SOLVERS:\n");
      summary.append(successResults);
    }

    // Append failed results
    if (failedCount > 0) {
      summary.append("\nFAILED SOLVERS:\n");
      summary.append(failedResults);
      summary.append("\nCheck console output for error details.\n");
    }

    System.out.println("\n" + summary.toString());

    // Choose message type based on results
    int messageType = (failedCount > 0) ? JOptionPane.WARNING_MESSAGE : JOptionPane.INFORMATION_MESSAGE;
    String title = (failedCount > 0) ? "Comparison Complete (with errors)" : "Comparison Complete";

    JOptionPane.showMessageDialog(null,
            summary.toString(),
            title,
            messageType);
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
   * Calculate method required by Calculation interface.
   * Not used directly - actions are handled by custom button methods.
   */
  @Override
  public void calculate() {
    // Not used - we use custom button methods instead
  }

  /**
   * Reset calculation method required by Calculation interface.
   */
  @Override
  public void resetCalculation() {
    currentConfig = null;
    configFileName = null;
    runStatus = "false";
    lastResults = null;
    if (control != null) {
      // Reset read-only fields (programmatically controlled)
      control.setValue("Config Name", "");
      control.setValue("Solver Count", "0");
      control.setValue("Run Status", "false");

      // Reset editable parameters to defaults
      control.setValue("Start Time", 0.0);
      control.setValue("End Time", 10.0);
      control.setValue("Step Size", 0.1);
      control.setValue("Tolerance", 1.0e-6);
      control.setValue("SPD", 10);
    }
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

    // Initialize read-only fields (programmatically controlled - will be updated when config is loaded)
    control.setValue("Config Name", "");
    control.setValue("Solver Count", "0");
    control.setValue("Run Status", "false");

    // Make the read-only fields appear greyed out (non-editable)
    control.setEditable("Config Name", false);
    control.setEditable("Solver Count", false);
    control.setEditable("Run Status", false);

    // Initialize editable input parameters (user can modify these)
    control.setValue("Start Time", 0.0);
    control.setValue("End Time", 10.0);
    control.setValue("Step Size", 0.1);
    control.setValue("Tolerance", 1.0e-6);
    control.setValue("SPD", 10);

    // 1. Set divider location FIRST - gives more space to Input Parameters panel
    // Increased from 200 to 350 to accommodate 8 total fields (3 read-only + 5 editable)
    control.setDividerLocation(250);

    // 2. Add buttons MIDDLE
    control.addButton("chooseConfig", "Choose Config");
    control.addButton("runComparison", "Run Comparison");
    control.addButton("showInfo", "Show Info");

    // 3. Set size LAST
    // Increased height from 500 to 600 to accommodate all input fields
    control.getMainFrame().setSize(400, 600);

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

