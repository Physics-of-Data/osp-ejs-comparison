/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * Writes comparison results to CSV files.
 */
public class CSVWriter {

  /**
   * Writes comparison results to a CSV file.
   *
   * @param filename Output filename (in results/ directory)
   * @param results List of comparison results
   * @throws IOException if file cannot be written
   */
  public static void writeToFile(String filename, List<ComparisonResult> results) throws IOException {
    String fullPath = "results/" + filename;

    try (PrintWriter writer = new PrintWriter(new FileWriter(fullPath))) {
      // Write header
      writer.println("solver,time,numerical,exact,abs_error,rel_error");

      // Write data
      for (ComparisonResult result : results) {
        writer.printf("%s,%.15e,%.15e,%.15e,%.15e,%.15e%n",
                result.getSolverName(),
                result.getTime(),
                result.getNumericalSolution(),
                result.getExactSolution(),
                result.getAbsoluteError(),
                result.getRelativeError());
      }
    }

    System.out.println("Results written to: " + fullPath);
  }

  /**
   * Writes multiple solver results to a single CSV file for comparison.
   *
   * @param filename Output filename
   * @param allResults Map of solver name to results list
   * @throws IOException if file cannot be written
   */
  public static void writeComparison(String filename, java.util.Map<String, List<ComparisonResult>> allResults) throws IOException {
    String fullPath = "results/" + filename;

    try (PrintWriter writer = new PrintWriter(new FileWriter(fullPath))) {
      // Write header
      writer.println("solver,time,numerical,exact,abs_error,rel_error");

      // Write data from all solvers
      for (java.util.Map.Entry<String, List<ComparisonResult>> entry : allResults.entrySet()) {
        for (ComparisonResult result : entry.getValue()) {
          writer.printf("%s,%.15e,%.15e,%.15e,%.15e,%.15e%n",
                  result.getSolverName(),
                  result.getTime(),
                  result.getNumericalSolution(),
                  result.getExactSolution(),
                  result.getAbsoluteError(),
                  result.getRelativeError());
        }
      }
    }

    System.out.println("Comparison results written to: " + fullPath);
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
