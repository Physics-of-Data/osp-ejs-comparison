/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import java.util.List;
import java.util.Map;

/**
 * Main application for comparing OSP and EJS ODE solvers.
 * Runs solvers, generates CSV output, and displays error plots.
 */
public class ComparisonApp {

  public static void main(String[] args) {
    System.out.println("╔════════════════════════════════════════════════════════╗");
    System.out.println("║  OSP vs EJS ODE Solvers Comparison                    ║");
    System.out.println("║  Test ODE: dy/dt = -y, y(0) = 5.0                     ║");
    System.out.println("║  Exact Solution: y(t) = 5*e^(-t)                      ║");
    System.out.println("╚════════════════════════════════════════════════════════╝");
    System.out.println();

    // Configuration
    double tStart = 0.0;
    double tEnd = 5.0;
    double stepSize = 0.1;
    double tolerance = 1e-6;

    // Run comparison
    SolverComparison comparison = new SolverComparison(tStart, tEnd, stepSize, tolerance);
    Map<String, List<ComparisonResult>> results = comparison.runComparison();

    // Write to CSV
    try {
      CSVWriter.writeComparison("solver_comparison.csv", results);
    } catch (Exception e) {
      System.err.println("Error writing CSV: " + e.getMessage());
      e.printStackTrace();
    }

    // Display statistics
    System.out.println("\n=== Error Statistics ===");
    for (Map.Entry<String, List<ComparisonResult>> entry : results.entrySet()) {
      String solverName = entry.getKey();
      List<ComparisonResult> solverResults = entry.getValue();

      if (solverResults.isEmpty()) {
        continue;
      }

      double maxAbsError = 0.0;
      double maxRelError = 0.0;
      double avgAbsError = 0.0;
      double avgRelError = 0.0;
      int count = 0;

      for (ComparisonResult result : solverResults) {
        double absErr = Math.abs(result.getAbsoluteError());
        double relErr = Math.abs(result.getRelativeError());

        maxAbsError = Math.max(maxAbsError, absErr);
        if (!Double.isNaN(relErr)) {
          maxRelError = Math.max(maxRelError, relErr);
        }

        avgAbsError += absErr;
        if (!Double.isNaN(relErr)) {
          avgRelError += relErr;
        }
        count++;
      }

      avgAbsError /= count;
      avgRelError /= count;

      System.out.printf("%-20s: Max Abs Error = %.3e, Avg Abs Error = %.3e%n",
              solverName, maxAbsError, avgAbsError);
      System.out.printf("%-20s: Max Rel Error = %.3e, Avg Rel Error = %.3e%n",
              "", maxRelError, avgRelError);
    }

    // Visualize results
    System.out.println("\n=== Generating Plots ===");
    ErrorPlotter plotter = new ErrorPlotter();
    plotter.plotComparison(results);

    System.out.println("\n✓ Comparison complete!");
    System.out.println("  - CSV file: results/solver_comparison.csv");
    System.out.println("  - Plots displayed in separate windows");
    System.out.println("\nClose plot windows to exit.");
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
