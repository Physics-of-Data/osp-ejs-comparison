#!/bin/bash
# Test runner to check why configs fail

CLASSPATH="out/production/osp-ejs-comparison:lib/json.jar:/storage/develop/opensourcephysics/00-core/osp.jar:/storage/develop/opensourcephysics/01-ejs/EJS/bin/ejs_lib.jar:/storage/develop/opensourcephysics/05-ode/adaptive-solvers/build"

echo "Testing configuration: $1"
echo "==========================================="

# Create a test Java program
cat > /tmp/TestRun.java << 'EOF'
import org.opensourcephysics.ode.comparison.*;
import java.util.*;

public class TestRun {
    public static void main(String[] args) throws Exception {
        String configFile = args[0];
        System.out.println("Loading: " + configFile);

        TestConfig config = ConfigParser.parse(configFile);
        ConfigParser.validate(config);

        System.out.println("\n=== Running Comparison ===\n");
        SolverComparison comparison = new SolverComparison(config);
        Map<String, List<ComparisonResult>> results = comparison.runComparison();

        System.out.println("\n=== RESULTS ===");
        System.out.println("Total solvers: " + results.size());
        for (Map.Entry<String, List<ComparisonResult>> entry : results.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue().size() + " steps");
        }
    }
}
EOF

javac -cp "$CLASSPATH" -d /tmp /tmp/TestRun.java
java -cp "$CLASSPATH:/tmp" TestRun "$1"

rm -f /tmp/TestRun.java /tmp/TestRun.class
