/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import org.opensourcephysics.numerics.ode_solvers.InterpolatorEventSolver;
import org.opensourcephysics.numerics.ode_solvers.rk.*;
import org.opensourcephysics.ode.Radau5;
import org.opensourcephysics.numerics.ODEAdaptiveSolver;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Compares OSP and EJS solvers on the same ODE problem.
 * Runs multiple solvers and collects error data for comparison.
 */
public class SolverComparison {

  private final double tStart;
  private final double tEnd;
  private final double stepSize;
  private final double tolerance;

  /**
   * Constructor
   * @param tStart Start time
   * @param tEnd End time
   * @param stepSize Step size for fixed-step solvers
   * @param tolerance Tolerance for adaptive solvers
   */
  public SolverComparison(double tStart, double tEnd, double stepSize, double tolerance) {
    this.tStart = tStart;
    this.tEnd = tEnd;
    this.stepSize = stepSize;
    this.tolerance = tolerance;
  }

  /**
   * Run comparison for all solvers
   * @return Map of solver name to results list
   */
  public Map<String, List<ComparisonResult>> runComparison() {
    Map<String, List<ComparisonResult>> allResults = new LinkedHashMap<>();

    System.out.println("=== Running Solver Comparison ===");
    System.out.println("Time range: [" + tStart + ", " + tEnd + "]");
    System.out.println("Step size: " + stepSize);
    System.out.println("Tolerance: " + tolerance);
    System.out.println();

    // EJS Fixed-Step Solvers
    allResults.put("EJS-Euler", runEjsSolver(new Euler(), "EJS-Euler"));
    allResults.put("EJS-EulerRichardson", runEjsSolver(new EulerRichardson(), "EJS-EulerRichardson"));
    allResults.put("EJS-RK4", runEjsSolver(new RK4(), "EJS-RK4"));

    // EJS Adaptive Solvers
    allResults.put("EJS-Dopri5", runEjsAdaptiveSolver(new Dopri5(), "EJS-Dopri5"));
    allResults.put("EJS-Dopri853", runEjsAdaptiveSolver(new Dopri853(), "EJS-Dopri853"));
    allResults.put("EJS-Radau5", runEjsAdaptiveSolver(new org.opensourcephysics.numerics.ode_solvers.rk.Radau5(), "EJS-Radau5"));

    // OSP Solvers
    allResults.put("OSP-Radau5", runOspSolver("OSP-Radau5"));

    System.out.println("\n=== Comparison Complete ===");
    return allResults;
  }

  /**
   * Run an EJS fixed-step solver
   */
  private List<ComparisonResult> runEjsSolver(Object solver, String name) {
    System.out.println("Running " + name + "...");
    List<ComparisonResult> results = new ArrayList<>();

    try {
      ODETestAdapterEjs odeAdapter = new ODETestAdapterEjs();
      InterpolatorEventSolver wrapper = new InterpolatorEventSolver(
              (org.opensourcephysics.numerics.ode_solvers.SolverEngine) solver, odeAdapter);

      wrapper.initialize(stepSize);
      wrapper.setStepSize(stepSize);
      wrapper.setInternalStepSize(stepSize);

      double[] state = odeAdapter.getState();
      double time = state[1];

      while (time < tEnd) {
        wrapper.step();
        state = odeAdapter.getState();
        time = state[1];
        double y = state[0];
        double exact = odeAdapter.getExactSolution(time);

        results.add(new ComparisonResult(time, y, exact, name));
      }

      System.out.println("  Completed: " + results.size() + " steps");
    } catch (Exception e) {
      System.err.println("  Error: " + e.getMessage());
      e.printStackTrace();
    }

    return results;
  }

  /**
   * Run an EJS adaptive solver
   */
  private List<ComparisonResult> runEjsAdaptiveSolver(Object solver, String name) {
    System.out.println("Running " + name + "...");
    List<ComparisonResult> results = new ArrayList<>();

    try {
      ODETestAdapterEjs odeAdapter = new ODETestAdapterEjs();
      InterpolatorEventSolver wrapper = new InterpolatorEventSolver(
              (org.opensourcephysics.numerics.ode_solvers.SolverEngine) solver, odeAdapter);

      wrapper.initialize(stepSize);
      wrapper.setStepSize(stepSize);
      wrapper.setInternalStepSize(stepSize);
      wrapper.setTolerances(tolerance, tolerance);

      double[] state = odeAdapter.getState();
      double time = state[1];

      while (time < tEnd) {
        wrapper.step();
        state = odeAdapter.getState();
        time = state[1];
        double y = state[0];
        double exact = odeAdapter.getExactSolution(time);

        results.add(new ComparisonResult(time, y, exact, name));
      }

      System.out.println("  Completed: " + results.size() + " steps");
    } catch (Exception e) {
      System.err.println("  Error: " + e.getMessage());
      e.printStackTrace();
    }

    return results;
  }

  /**
   * Run an OSP solver
   */
  private List<ComparisonResult> runOspSolver(String name) {
    System.out.println("Running " + name + "...");
    List<ComparisonResult> results = new ArrayList<>();

    try {
      ODETest ode = new ODETest();
      ODEAdaptiveSolver solver = new Radau5(ode);
      solver.setStepSize(stepSize);
      solver.setTolerance(tolerance);

      double[] state = ode.getState();
      double time = state[1];

      while (time < tEnd) {
        solver.step();
        state = ode.getState();
        time = state[1];
        double y = state[0];
        double exact = ode.getExactSolution(time);

        results.add(new ComparisonResult(time, y, exact, name));
      }

      System.out.println("  Completed: " + results.size() + " steps");
    } catch (Exception e) {
      System.err.println("  Error: " + e.getMessage());
      e.printStackTrace();
    }

    return results;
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
