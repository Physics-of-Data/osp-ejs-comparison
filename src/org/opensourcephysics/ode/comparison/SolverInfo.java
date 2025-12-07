/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

/**
 * Information about a detected solver including its type and integration requirements.
 */
public class SolverInfo {

  public enum SolverType {
    EJS_FIXED_STEP,      // EJS solver, fixed step (implements SolverEngine, not adaptive)
    EJS_ADAPTIVE,        // EJS solver, adaptive (implements SolverEngine with adaptive methods)
    OSP_FIXED_STEP,      // OSP solver, fixed step (extends ODESolver)
    OSP_ADAPTIVE,        // OSP solver, adaptive (extends ODEAdaptiveSolver)
    UNKNOWN              // Could not determine type
  }

  private final Class<?> solverClass;
  private final SolverType type;
  private final String displayName;

  public SolverInfo(Class<?> solverClass, SolverType type, String displayName) {
    this.solverClass = solverClass;
    this.type = type;
    this.displayName = displayName;
  }

  public Class<?> getSolverClass() {
    return solverClass;
  }

  public SolverType getType() {
    return type;
  }

  public String getDisplayName() {
    return displayName;
  }

  public boolean isEJS() {
    return type == SolverType.EJS_FIXED_STEP || type == SolverType.EJS_ADAPTIVE;
  }

  public boolean isOSP() {
    return type == SolverType.OSP_FIXED_STEP || type == SolverType.OSP_ADAPTIVE;
  }

  public boolean isAdaptive() {
    return type == SolverType.EJS_ADAPTIVE || type == SolverType.OSP_ADAPTIVE;
  }

  public boolean needsWrapper() {
    // EJS solvers need InterpolatorEventSolver wrapper
    return isEJS();
  }

  @Override
  public String toString() {
    return String.format("SolverInfo[%s, %s, %s]",
                         displayName,
                         type,
                         solverClass.getName());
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
