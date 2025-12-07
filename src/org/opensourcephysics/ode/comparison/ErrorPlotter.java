/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import org.opensourcephysics.display.*;
import org.opensourcephysics.frames.PlotFrame;

import java.awt.Color;
import java.util.List;
import java.util.Map;

/**
 * Visualization class for plotting error comparisons between solvers.
 * Uses OSP's plotting framework to create interactive plots.
 */
public class ErrorPlotter {

  private PlotFrame absErrorFrame;
  private PlotFrame relErrorFrame;

  private static final Color[] COLORS = {
          Color.BLUE, Color.RED, Color.GREEN, Color.ORANGE,
          Color.MAGENTA, Color.CYAN, Color.PINK
  };

  /**
   * Constructor - creates plot frames
   */
  public ErrorPlotter() {
    // Absolute error plot
    absErrorFrame = new PlotFrame("Time", "Absolute Error", "Solver Comparison: Absolute Error");
    absErrorFrame.setLogScale(false, true);  // Log scale for y-axis
    absErrorFrame.setLocation(50, 50);
    absErrorFrame.setSize(800, 600);

    // Relative error plot
    relErrorFrame = new PlotFrame("Time", "Relative Error", "Solver Comparison: Relative Error");
    relErrorFrame.setLogScale(false, true);  // Log scale for y-axis
    relErrorFrame.setLocation(900, 50);
    relErrorFrame.setSize(800, 600);
  }

  /**
   * Plot comparison results for all solvers
   *
   * @param allResults Map of solver name to results list
   */
  public void plotComparison(Map<String, List<ComparisonResult>> allResults) {
    int colorIndex = 0;

    for (Map.Entry<String, List<ComparisonResult>> entry : allResults.entrySet()) {
      String solverName = entry.getKey();
      List<ComparisonResult> results = entry.getValue();
      Color color = COLORS[colorIndex % COLORS.length];

      plotSolver(solverName, results, color);
      colorIndex++;
    }

    absErrorFrame.setVisible(true);
    relErrorFrame.setVisible(true);
  }

  /**
   * Plot results for a single solver
   */
  private void plotSolver(String solverName, List<ComparisonResult> results, Color color) {
    Dataset absErrorData = new Dataset();
    Dataset relErrorData = new Dataset();

    absErrorData.setMarkerColor(color);
    absErrorData.setConnected(true);
    absErrorData.setMarkerShape(Dataset.NO_MARKER);

    relErrorData.setMarkerColor(color);
    relErrorData.setConnected(true);
    relErrorData.setMarkerShape(Dataset.NO_MARKER);

    for (ComparisonResult result : results) {
      double time = result.getTime();
      double absError = Math.abs(result.getAbsoluteError());
      double relError = Math.abs(result.getRelativeError());

      // Only plot non-zero errors for log scale
      if (absError > 0) {
        absErrorData.append(time, absError);
      }
      if (relError > 0 && !Double.isNaN(relError)) {
        relErrorData.append(time, relError);
      }
    }

    absErrorFrame.addDrawable(absErrorData);
    absErrorFrame.setMessage(solverName, absErrorData.getIndex());

    relErrorFrame.addDrawable(relErrorData);
    relErrorFrame.setMessage(solverName, relErrorData.getIndex());
  }

  /**
   * Clear all plots
   */
  public void clearPlots() {
    absErrorFrame.clearDrawables();
    relErrorFrame.clearDrawables();
  }

  /**
   * Close all plot windows
   */
  public void close() {
    absErrorFrame.setVisible(false);
    relErrorFrame.setVisible(false);
    absErrorFrame.dispose();
    relErrorFrame.dispose();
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
