/*
 * Open Source Physics software is free software as described near the bottom of this code file.
 *
 * For additional information and documentation on Open Source Physics please see:
 * <http://www.opensourcephysics.org/>
 */

package org.opensourcephysics.ode.comparison;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

/**
 * Dynamically loads classes from JAR files or directories at runtime.
 * Used to load ODE solvers from various sources without requiring them
 * to be on the compile-time classpath.
 */
public class DynamicClassLoader {

  /**
   * Load a class from a JAR file or directory
   *
   * @param location Path to JAR file or compiled classes directory, or "classpath" to search current classpath
   * @param className Simple class name to search for (e.g., "Dopri5")
   * @return The loaded Class object
   * @throws Exception if class cannot be found or loaded
   */
  public static Class<?> loadClass(String location, String className) throws Exception {
    // Handle special "classpath" location
    if ("classpath".equalsIgnoreCase(location)) {
      return loadFromClasspath(className);
    }

    File file = new File(location);

    if (!file.exists()) {
      throw new IllegalArgumentException("Location does not exist: " + location);
    }

    // Create URL classloader for the location
    URL[] urls = new URL[] { file.toURI().toURL() };
    URLClassLoader classLoader = new URLClassLoader(urls, DynamicClassLoader.class.getClassLoader());

    // Find the full class name
    String fullClassName = findClassName(file, className);

    if (fullClassName == null) {
      throw new ClassNotFoundException("Could not find class matching: " + className + " in " + location);
    }

    System.out.println("Loading class: " + fullClassName + " from " + location);

    // Load and return the class
    return classLoader.loadClass(fullClassName);
  }

  /**
   * Load a class from the current classpath by simple name
   *
   * @param simpleName Simple class name to search for (e.g., "Radau5", "Dopri853")
   * @return The loaded Class object
   * @throws ClassNotFoundException if class cannot be found
   */
  private static Class<?> loadFromClasspath(String simpleName) throws ClassNotFoundException {
    // Try common package prefixes for adaptive-solvers
    String[] packagePrefixes = {
      "org.opensourcephysics.ode.",
      "org.opensourcephysics.ode.IRK.",
      "org.opensourcephysics.numerics."
    };

    for (String prefix : packagePrefixes) {
      try {
        String fullClassName = prefix + simpleName;
        Class<?> clazz = Class.forName(fullClassName);
        System.out.println("Loading class: " + fullClassName + " from classpath");
        return clazz;
      } catch (ClassNotFoundException e) {
        // Try next prefix
      }
    }

    // If not found with any prefix, throw exception
    throw new ClassNotFoundException("Could not find class matching: " + simpleName + " in classpath");
  }

  /**
   * Find the full class name matching the simple name
   *
   * @param location JAR file or directory
   * @param simpleName Simple class name to search for
   * @return Full class name (e.g., "org.opensourcephysics.numerics.ode_solvers.rk.Dopri5")
   */
  private static String findClassName(File location, String simpleName) throws Exception {
    if (location.isFile() && location.getName().endsWith(".jar")) {
      return findClassInJar(location, simpleName);
    } else if (location.isDirectory()) {
      return findClassInDirectory(location, location, simpleName);
    }
    return null;
  }

  /**
   * Find class in JAR file
   */
  private static String findClassInJar(File jarFile, String simpleName) throws Exception {
    try (JarFile jar = new JarFile(jarFile)) {
      Enumeration<JarEntry> entries = jar.entries();

      String firstMatch = null;
      String bestMatch = null;

      while (entries.hasMoreElements()) {
        JarEntry entry = entries.nextElement();
        String name = entry.getName();

        // Look for .class files
        if (name.endsWith(".class")) {
          // Convert path to class name: org/foo/Bar.class -> org.foo.Bar
          String className = name.substring(0, name.length() - 6).replace('/', '.');

          // Check if this matches our simple name
          if (className.endsWith("." + simpleName) || className.equals(simpleName)) {
            if (firstMatch == null) {
              firstMatch = className;
            }

            // Prefer ode_solvers package for EJS solvers (they implement SolverEngine)
            if (className.contains("ode_solvers")) {
              bestMatch = className;
            }
          }
        }
      }

      // Return best match if found, otherwise first match
      return bestMatch != null ? bestMatch : firstMatch;
    }
  }

  /**
   * Find class in directory (recursively)
   */
  private static String findClassInDirectory(File root, File current, String simpleName) {
    if (current.isDirectory()) {
      File[] files = current.listFiles();
      if (files != null) {
        for (File file : files) {
          String result = findClassInDirectory(root, file, simpleName);
          if (result != null) {
            return result;
          }
        }
      }
    } else if (current.getName().endsWith(".class")) {
      // Get relative path from root
      String relativePath = root.toURI().relativize(current.toURI()).getPath();
      // Convert to class name
      String className = relativePath.substring(0, relativePath.length() - 6).replace('/', '.');

      // Check if this matches our simple name
      if (className.endsWith("." + simpleName) || className.equals(simpleName)) {
        return className;
      }
    }

    return null;
  }

  /**
   * Get all classes in a JAR or directory (for debugging/listing)
   */
  public static List<String> listAllClasses(String location) throws Exception {
    File file = new File(location);
    List<String> classes = new ArrayList<>();

    if (file.isFile() && file.getName().endsWith(".jar")) {
      try (JarFile jar = new JarFile(file)) {
        Enumeration<JarEntry> entries = jar.entries();
        while (entries.hasMoreElements()) {
          JarEntry entry = entries.nextElement();
          String name = entry.getName();
          if (name.endsWith(".class")) {
            classes.add(name.substring(0, name.length() - 6).replace('/', '.'));
          }
        }
      }
    } else if (file.isDirectory()) {
      listClassesInDirectory(file, file, classes);
    }

    return classes;
  }

  private static void listClassesInDirectory(File root, File current, List<String> classes) {
    if (current.isDirectory()) {
      File[] files = current.listFiles();
      if (files != null) {
        for (File f : files) {
          listClassesInDirectory(root, f, classes);
        }
      }
    } else if (current.getName().endsWith(".class")) {
      String relativePath = root.toURI().relativize(current.toURI()).getPath();
      classes.add(relativePath.substring(0, relativePath.length() - 6).replace('/', '.'));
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
