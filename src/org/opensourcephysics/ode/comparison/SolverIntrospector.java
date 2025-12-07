/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import org.opensourcephysics.numerics.ODEAdaptiveSolver;
import org.opensourcephysics.numerics.ODESolver;
import org.opensourcephysics.ode.comparison.SolverInfo.SolverType;

import java.lang.reflect.Method;

/**
 * Introspects loaded solver classes to determine their type and integration requirements.
 * Uses reflection to detect whether a solver is from EJS or OSP, and whether it's
 * fixed-step or adaptive.
 */
public class SolverIntrospector {

  /**
   * Analyze a solver class and return information about it
   *
   * @param solverClass The loaded solver class
   * @param displayName Display name for the solver
   * @return SolverInfo containing type and integration details
   */
  public static SolverInfo inspect(Class<?> solverClass, String displayName) {
    System.out.println("Inspecting solver: " + solverClass.getName());

    SolverType type = detectSolverType(solverClass);

    System.out.println("  Detected type: " + type);

    return new SolverInfo(solverClass, type, displayName);
  }

  /**
   * Detect the solver type by checking class hierarchy and interfaces
   */
  private static SolverType detectSolverType(Class<?> clazz) {
    // Check if it's an OSP solver first (more specific check)
    if (ODEAdaptiveSolver.class.isAssignableFrom(clazz)) {
      return SolverType.OSP_ADAPTIVE;
    }

    if (ODESolver.class.isAssignableFrom(clazz)) {
      return SolverType.OSP_FIXED_STEP;
    }

    // Check if it's an EJS solver (implements SolverEngine or ODESolverInterpolator)
    if (implementsInterface(clazz, "org.opensourcephysics.numerics.ode_solvers.SolverEngine") ||
        implementsInterface(clazz, "org.opensourcephysics.numerics.ODESolverInterpolator")) {
      // Check if it has adaptive capabilities
      if (hasAdaptiveMethods(clazz)) {
        return SolverType.EJS_ADAPTIVE;
      } else {
        return SolverType.EJS_FIXED_STEP;
      }
    }

    return SolverType.UNKNOWN;
  }

  /**
   * Check if class implements a specific interface (by name to avoid compile-time dependency)
   */
  private static boolean implementsInterface(Class<?> clazz, String interfaceName) {
    // Check direct interfaces
    for (Class<?> iface : clazz.getInterfaces()) {
      if (iface.getName().equals(interfaceName)) {
        return true;
      }
    }

    // Check superclass interfaces recursively
    Class<?> superClass = clazz.getSuperclass();
    if (superClass != null) {
      return implementsInterface(superClass, interfaceName);
    }

    return false;
  }

  /**
   * Check if the solver has adaptive step methods (heuristic for EJS solvers)
   * Adaptive solvers typically have methods like setTolerance, getOptimalStepSize, etc.
   */
  private static boolean hasAdaptiveMethods(Class<?> clazz) {
    Method[] methods = clazz.getMethods();

    for (Method method : methods) {
      String name = method.getName();
      // Look for common adaptive solver methods
      if (name.equals("setTolerance") ||
          name.equals("getTolerance") ||
          name.equals("getOptimalStepSize") ||
          name.equals("setTolerances")) {
        return true;
      }
    }

    return false;
  }

  /**
   * Get a description of what adapter/wrapper is needed for this solver
   */
  public static String getIntegrationDescription(SolverInfo info) {
    switch (info.getType()) {
      case EJS_FIXED_STEP:
        return "EJS fixed-step solver - requires InterpolatorEventSolver wrapper and ODETestAdapterEjs";
      case EJS_ADAPTIVE:
        return "EJS adaptive solver - requires InterpolatorEventSolver wrapper and ODETestAdapterEjs";
      case OSP_FIXED_STEP:
        return "OSP fixed-step solver - uses directly with ODETest";
      case OSP_ADAPTIVE:
        return "OSP adaptive solver - uses directly with ODETest";
      default:
        return "Unknown solver type - cannot determine integration method";
    }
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
