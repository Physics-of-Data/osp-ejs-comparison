package org.opensourcephysics.ode.comparison;

/**
 * Simple test to verify JSON configuration parsing works
 */
public class TestConfigParsing {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java TestConfigParsing <config.json>");
            System.exit(1);
        }

        try {
            System.out.println("Loading configuration: " + args[0]);
            TestConfig config = ConfigParser.parse(args[0]);

            System.out.println("\n=== Configuration Details ===");
            System.out.println("Test Parameters:");
            System.out.println("  tStart: " + config.getTStart());
            System.out.println("  tEnd: " + config.getTEnd());
            System.out.println("  stepSize: " + config.getStepSize());
            System.out.println("  tolerance: " + config.getTolerance());

            System.out.println("\nSolvers (" + config.getSolvers().size() + "):");
            for (SolverConfig solver : config.getSolvers()) {
                System.out.println("\n  " + solver.getName() + ":");
                System.out.println("    Location: " + solver.getLocation());
                if (solver.getDescription() != null) {
                    System.out.println("    Description: " + solver.getDescription());
                }
                if (solver.getSource() != null) {
                    System.out.println("    Source: " + solver.getSource());
                }

                // Try to load the class
                try {
                    System.out.print("    Loading class... ");
                    Class<?> clazz = DynamicClassLoader.loadClass(
                        solver.getLocation(),
                        solver.getName()
                    );
                    System.out.println("SUCCESS: " + clazz.getName());

                    // Introspect the solver
                    SolverInfo info = SolverIntrospector.inspect(clazz, solver.getName());
                    System.out.println("    Type: " + info.getType());
                    System.out.println("    " + SolverIntrospector.getIntegrationDescription(info));

                } catch (Exception e) {
                    System.out.println("FAILED: " + e.getMessage());
                }
            }

            System.out.println("\n=== Parsing Successful ===\n");

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
