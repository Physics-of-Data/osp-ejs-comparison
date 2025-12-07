/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import java.util.ArrayList;
import java.util.List;

/**
 * Complete test configuration loaded from JSON file.
 * Contains the list of solvers to test and test parameters.
 */
public class TestConfig {
  private List<SolverConfig> solvers = new ArrayList<>();
  private double tStart = 0.0;
  private double tEnd = 10.0;
  private double stepSize = 0.1;
  private double tolerance = 1.0e-6;

  public List<SolverConfig> getSolvers() {
    return solvers;
  }

  public void setSolvers(List<SolverConfig> solvers) {
    this.solvers = solvers;
  }

  public void addSolver(SolverConfig solver) {
    this.solvers.add(solver);
  }

  public double getTStart() {
    return tStart;
  }

  public void setTStart(double tStart) {
    this.tStart = tStart;
  }

  public double getTEnd() {
    return tEnd;
  }

  public void setTEnd(double tEnd) {
    this.tEnd = tEnd;
  }

  public double getStepSize() {
    return stepSize;
  }

  public void setStepSize(double stepSize) {
    this.stepSize = stepSize;
  }

  public double getTolerance() {
    return tolerance;
  }

  public void setTolerance(double tolerance) {
    this.tolerance = tolerance;
  }

  @Override
  public String toString() {
    return String.format("TestConfig[solvers=%d, t=[%.1f, %.1f], step=%.3f, tol=%.1e]",
                         solvers.size(), tStart, tEnd, stepSize, tolerance);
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
