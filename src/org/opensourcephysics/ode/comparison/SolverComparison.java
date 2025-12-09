/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import org.opensourcephysics.numerics.ode_solvers.InterpolatorEventSolver;
import org.opensourcephysics.numerics.ODEAdaptiveSolver;
import org.opensourcephysics.numerics.ODESolver;
import org.opensourcephysics.ode.comparison.SolverInfo.SolverType;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Compares ODE solvers loaded dynamically from JSON configuration.
 * Can test solvers from any source (OSP, EJS, custom) without code changes.
 */
public class SolverComparison {

  private final TestConfig config;

  /**
   * Constructor with JSON-based configuration
   * @param config Test configuration loaded from JSON
   */
  public SolverComparison(TestConfig config) {
    this.config = config;
  }

  /**
   * Legacy constructor for backward compatibility
   */
  public SolverComparison(double tStart, double tEnd, double stepSize, double tolerance) {
    this.config = new TestConfig();
    config.setTStart(tStart);
    config.setTEnd(tEnd);
    config.setStepSize(stepSize);
    config.setTolerance(tolerance);
  }

  /**
   * Run comparison for all configured solvers
   * @return Map of solver name to results list (empty list indicates failure)
   */
  public Map<String, List<ComparisonResult>> runComparison() {
    Map<String, List<ComparisonResult>> allResults = new LinkedHashMap<>();

    System.out.println("=== Running Solver Comparison ===");
    System.out.println("Time range: [" + config.getTStart() + ", " + config.getTEnd() + "]");
    System.out.println("Step size: " + config.getStepSize());
    System.out.println("Tolerance: " + config.getTolerance());
    System.out.println("Solvers to test: " + config.getSolvers().size());
    System.out.println();

    // Run each configured solver
    for (SolverConfig solverConfig : config.getSolvers()) {
      String displayName = solverConfig.getDescription() != null && !solverConfig.getDescription().isEmpty()
                           ? solverConfig.getDescription()
                           : solverConfig.getName();

      try {
        // Create processing label with name and description for clarity
        String processingLabel = solverConfig.getName();
        if (solverConfig.getDescription() != null && !solverConfig.getDescription().isEmpty()) {
          processingLabel += " (" + solverConfig.getDescription() + ")";
        }
        System.out.println("--- Processing: " + processingLabel + " ---");

        // Load the solver class dynamically
        Class<?> solverClass = DynamicClassLoader.loadClass(
                solverConfig.getLocation(),
                solverConfig.getName()
        );

        // Introspect to determine solver type
        SolverInfo info = SolverIntrospector.inspect(solverClass, solverConfig.getName());
        System.out.println("  " + SolverIntrospector.getIntegrationDescription(info));

        // Use description if available, otherwise use source prefix
        if (solverConfig.getDescription() != null && !solverConfig.getDescription().isEmpty()) {
          displayName = solverConfig.getDescription();
        } else if (solverConfig.getSource() != null && !solverConfig.getSource().isEmpty()) {
          displayName = solverConfig.getSource() + "-" + info.getDisplayName();
        } else {
          displayName = info.getDisplayName();
        }

        // Run the solver based on its type
        List<ComparisonResult> results = runDynamicSolver(info);
        allResults.put(displayName, results);

      } catch (Exception e) {
        System.err.println("  Failed to run solver: " + solverConfig.getName());
        System.err.println("  Error: " + e.getMessage());
        e.printStackTrace();

        // Add empty list to indicate failure but track which solver was attempted
        allResults.put(displayName + " [FAILED]", new ArrayList<>());
      }

      System.out.println();
    }

    System.out.println("=== Comparison Complete ===");
    return allResults;
  }

  /**
   * Run a dynamically loaded solver based on its detected type
   */
  private List<ComparisonResult> runDynamicSolver(SolverInfo info) throws Exception {
    switch (info.getType()) {
      case EJS_FIXED_STEP:
      case EJS_ADAPTIVE:
        // EJS solvers - pass the class to runEjsSolver for instantiation
        boolean isAdaptive = (info.getType() == SolverType.EJS_ADAPTIVE);
        return runEjsSolverDynamic(info.getSolverClass(), info.getDisplayName(), isAdaptive);
      case OSP_ADAPTIVE:
        return runOspAdaptiveSolver(info.getSolverClass(), info.getDisplayName());
      case OSP_FIXED_STEP:
        return runOspFixedStepSolver(info.getSolverClass(), info.getDisplayName());
      default:
        throw new IllegalArgumentException("Unknown solver type: " + info.getType());
    }
  }

  /**
   * Run an EJS solver from a dynamically loaded class
   */
  private List<ComparisonResult> runEjsSolverDynamic(Class<?> solverClass, String name, boolean isAdaptive) {
    System.out.println("Running " + name + "...");
    List<ComparisonResult> results = new ArrayList<>();

    try {
      ODETestAdapterEjs odeAdapter = new ODETestAdapterEjs();

      // Instantiate the solver (ode_solvers package solvers use no-arg constructor)
      Object solver = solverClass.newInstance();

      InterpolatorEventSolver wrapper = new InterpolatorEventSolver(
              (org.opensourcephysics.numerics.ode_solvers.SolverEngine) solver, odeAdapter);

      wrapper.initialize(config.getStepSize());
      wrapper.setStepSize(config.getStepSize());
      wrapper.setInternalStepSize(config.getStepSize());

      if (isAdaptive) {
        wrapper.setTolerances(config.getTolerance(), config.getTolerance());
      }

      double[] state = odeAdapter.getState();
      double time = state[1];

      System.out.println("  Initial state: y=" + state[0] + ", t=" + time);
      System.out.println("  Target end time: " + config.getTEnd());

      while (time < config.getTEnd()) {
        wrapper.step();
        state = odeAdapter.getState();
        time = state[1];
        double y = state[0];
        double exact = odeAdapter.getExactSolution(time);

        results.add(new ComparisonResult(time, y, exact, name));

        // Safety check to prevent infinite loops
        if (results.size() > 100000) {
          System.err.println("  Warning: Too many steps, stopping");
          break;
        }
      }

      System.out.println("  Completed: " + results.size() + " steps");
    } catch (Exception e) {
      System.err.println("  Error: " + e.getMessage());
      e.printStackTrace();
    }

    return results;
  }

  /**
   * Run an OSP adaptive solver (dynamically loaded)
   */
  private List<ComparisonResult> runOspAdaptiveSolver(Class<?> solverClass, String name) {
    System.out.println("Running " + name + "...");
    List<ComparisonResult> results = new ArrayList<>();

    try {
      ODETest ode = new ODETest();

      // Instantiate solver using reflection
      ODEAdaptiveSolver solver = (ODEAdaptiveSolver) solverClass
              .getConstructor(org.opensourcephysics.numerics.ODE.class)
              .newInstance(ode);

      solver.setStepSize(config.getStepSize());
      solver.setTolerance(config.getTolerance());

      double[] state = ode.getState();
      double time = state[1];

      System.out.println("  Initial state: y=" + state[0] + ", t=" + time);
      System.out.println("  Target end time: " + config.getTEnd());

      while (time < config.getTEnd()) {
        solver.step();
        state = ode.getState();
        time = state[1];
        double y = state[0];
        double exact = ode.getExactSolution(time);

        results.add(new ComparisonResult(time, y, exact, name));

        // Safety check
        if (results.size() > 100000) {
          System.err.println("  Warning: Too many steps, stopping");
          break;
        }
      }

      System.out.println("  Completed: " + results.size() + " steps");
      System.out.println("  Final state: y=" + state[0] + ", t=" + time);
    } catch (Exception e) {
      System.err.println("  Error: " + e.getMessage());
      e.printStackTrace();
    }

    return results;
  }

  /**
   * Run an OSP fixed-step solver (dynamically loaded)
   */
  private List<ComparisonResult> runOspFixedStepSolver(Class<?> solverClass, String name) {
    System.out.println("Running " + name + "...");
    List<ComparisonResult> results = new ArrayList<>();

    try {
      ODETest ode = new ODETest();

      // Instantiate solver using reflection
      ODESolver solver = (ODESolver) solverClass
              .getConstructor(org.opensourcephysics.numerics.ODE.class)
              .newInstance(ode);

      solver.setStepSize(config.getStepSize());

      double[] state = ode.getState();
      double time = state[1];

      while (time < config.getTEnd()) {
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
