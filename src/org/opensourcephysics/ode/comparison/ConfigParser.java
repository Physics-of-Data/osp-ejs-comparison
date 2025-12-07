/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Parses JSON configuration files for solver comparison tests.
 * Uses org.json library for JSON parsing.
 */
public class ConfigParser {

  /**
   * Load and parse a JSON configuration file
   *
   * @param jsonFilePath Path to JSON file
   * @return Parsed TestConfig object
   * @throws IOException if file cannot be read
   */
  public static TestConfig parse(String jsonFilePath) throws IOException {
    System.out.println("Loading configuration from: " + jsonFilePath);

    // Read file contents
    String content = new String(Files.readAllBytes(Paths.get(jsonFilePath)));

    // Parse JSON
    JSONObject root = new JSONObject(content);

    TestConfig config = new TestConfig();

    // Parse test configuration
    if (root.has("testConfiguration")) {
      JSONObject testConfig = root.getJSONObject("testConfiguration");
      if (testConfig.has("tStart")) {
        config.setTStart(testConfig.getDouble("tStart"));
      }
      if (testConfig.has("tEnd")) {
        config.setTEnd(testConfig.getDouble("tEnd"));
      }
      if (testConfig.has("stepSize")) {
        config.setStepSize(testConfig.getDouble("stepSize"));
      }
      if (testConfig.has("tolerance")) {
        config.setTolerance(testConfig.getDouble("tolerance"));
      }
    }

    // Parse solvers array
    if (root.has("solvers")) {
      JSONArray solversArray = root.getJSONArray("solvers");

      for (int i = 0; i < solversArray.length(); i++) {
        JSONObject solverObj = solversArray.getJSONObject(i);

        SolverConfig solver = new SolverConfig();

        // Required fields
        if (!solverObj.has("name")) {
          throw new IllegalArgumentException("Solver at index " + i + " missing required field 'name'");
        }
        solver.setName(solverObj.getString("name"));

        if (!solverObj.has("location")) {
          throw new IllegalArgumentException("Solver at index " + i + " missing required field 'location'");
        }
        solver.setLocation(solverObj.getString("location"));

        // Optional fields
        if (solverObj.has("description")) {
          solver.setDescription(solverObj.getString("description"));
        }
        if (solverObj.has("source")) {
          solver.setSource(solverObj.getString("source"));
        }

        config.addSolver(solver);
      }
    }

    System.out.println("Loaded configuration: " + config);
    System.out.println("  Solvers: " + config.getSolvers().size());

    return config;
  }

  /**
   * Validate a configuration
   */
  public static void validate(TestConfig config) throws IllegalArgumentException {
    if (config.getSolvers().isEmpty()) {
      throw new IllegalArgumentException("Configuration must have at least one solver");
    }

    for (SolverConfig solver : config.getSolvers()) {
      if (solver.getName() == null || solver.getName().trim().isEmpty()) {
        throw new IllegalArgumentException("Solver must have a name");
      }
      if (solver.getLocation() == null || solver.getLocation().trim().isEmpty()) {
        throw new IllegalArgumentException("Solver '" + solver.getName() + "' must have a location");
      }
    }

    if (config.getTStart() >= config.getTEnd()) {
      throw new IllegalArgumentException("tStart must be less than tEnd");
    }

    if (config.getStepSize() <= 0) {
      throw new IllegalArgumentException("stepSize must be positive");
    }

    if (config.getTolerance() <= 0) {
      throw new IllegalArgumentException("tolerance must be positive");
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
