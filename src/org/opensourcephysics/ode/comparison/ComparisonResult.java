/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

/**
 * Data structure to hold comparison results for a single time step.
 * Stores time, numerical solution, exact solution, and error metrics.
 */
public class ComparisonResult {
  private final double time;
  private final double numericalSolution;
  private final double exactSolution;
  private final double absoluteError;
  private final double relativeError;
  private final String solverName;

  /**
   * Constructor
   * @param time Current time
   * @param numericalSolution Numerical solution from solver
   * @param exactSolution Exact/reference solution
   * @param solverName Name of the solver
   */
  public ComparisonResult(double time, double numericalSolution, double exactSolution, String solverName) {
    this.time = time;
    this.numericalSolution = numericalSolution;
    this.exactSolution = exactSolution;
    this.solverName = solverName;
    this.absoluteError = numericalSolution - exactSolution;
    this.relativeError = (exactSolution != 0.0) ? absoluteError / exactSolution : Double.NaN;
  }

  public double getTime() {
    return time;
  }

  public double getNumericalSolution() {
    return numericalSolution;
  }

  public double getExactSolution() {
    return exactSolution;
  }

  public double getAbsoluteError() {
    return absoluteError;
  }

  public double getRelativeError() {
    return relativeError;
  }

  public String getSolverName() {
    return solverName;
  }

  @Override
  public String toString() {
    return String.format("%s: t=%.3f, y=%.6f, exact=%.6f, abs_err=%.6e, rel_err=%.6e",
            solverName, time, numericalSolution, exactSolution, absoluteError, relativeError);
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
