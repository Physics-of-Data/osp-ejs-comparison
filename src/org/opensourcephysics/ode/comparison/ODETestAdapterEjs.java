/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import org.opensourcephysics.numerics.ode_solvers.EjsS_ODE;
import org.opensourcephysics.numerics.ode_solvers.InterpolatorEventSolver;

/**
 * Adapter that wraps ODETest (which implements ODE interface for adaptive-solvers)
 * and makes it work with EJS solvers (which require EjsS_ODE interface).
 *
 * This allows us to use the same test ODE with both solver frameworks.
 */
public class ODETestAdapterEjs implements EjsS_ODE {
  private ODETest odeTest;
  private double[] state;

  public ODETestAdapterEjs() {
    odeTest = new ODETest();
    state = odeTest.getState();  // Use ODETest's initial state directly
  }

  @Override
  public double[] getState() {
    return state;
  }

  @Override
  public void getRate(double[] state, double[] rate) {
    // ODETest.getRate already handles state arrays with [y, t] format
    // Just pass through directly
    odeTest.getRate(state, rate);
  }

  @Override
  public double getIndependentVariableValue() {
    return state[1];  // Return current time
  }

  @Override
  public double getInternalStepSize() {
    return 0.1;  // Default step size
  }

  @Override
  public void setEnabled(boolean enabled) {
    // Not used in simple demos
  }

  @Override
  public double step() {
    // Handled by InterpolatorEventSolver
    return 0;
  }

  @Override
  public double solverStep() {
    // Handled by InterpolatorEventSolver
    return 0;
  }

  public void initializeSolver() {
    // Not needed - handled by main
  }

  public void resetSolver() {
    // Not needed for simple demo
  }

  public void automaticResetSolver() {
    // Not needed for simple demo
  }

  @Override
  public String setSolverClass(String solverClassName) {
    // Not needed for simple demo
    return solverClassName;
  }

  @Override
  public void setSolverClass(Class<?> solverClass) {
    // Not needed for simple demo
  }

  @Override
  public InterpolatorEventSolver getEventSolver() {
    return null;  // Not used in simple demos
  }

  // Optional method for symplectic solvers
  public boolean isAccelerationIndependentOfVelocity() {
    return true;
  }

  /**
   * Get the exact solution for comparison purposes
   */
  public double getExactSolution(double t) {
    return odeTest.getExactSolution(t);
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
