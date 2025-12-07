#!/bin/bash
# Quick test script for JSON configuration loading

cd "$(dirname "$0")"

CLASSPATH="bin:lib/json.jar:/storage/develop/opensourcephysics/00-core/osp.jar:/storage/develop/opensourcephysics/01-ejs/EJS/bin/ejs_lib.jar:/storage/develop/opensourcephysics/05-ode/adaptive-solvers/build"

echo "Testing JSON Configuration Loading..."
echo "======================================"
echo

# Test 1: Load and parse OSP adaptive config
echo "Test 1: Loading osp-adaptive.json"
echo "----------------------------------"
java -cp "$CLASSPATH" org.opensourcephysics.ode.comparison.ConfigParser config-examples/osp-adaptive.json
echo

# Test 2: List classes in EJS library
echo "Test 2: Testing DynamicClassLoader with EJS library"
echo "---------------------------------------------------"
cat > /tmp/test-loader.java << 'EOF'
import org.opensourcephysics.ode.comparison.DynamicClassLoader;
import java.util.List;

public class TestLoader {
    public static void main(String[] args) throws Exception {
        System.out.println("Searching for Dopri5 in EJS library...");
        Class<?> clazz = DynamicClassLoader.loadClass(
            "/storage/develop/opensourcephysics/01-ejs/EJS/bin/ejs_lib.jar",
            "Dopri5"
        );
        System.out.println("Found: " + clazz.getName());
    }
}
EOF

javac -cp "$CLASSPATH" -d /tmp /tmp/test-loader.java 2>/dev/null
java -cp "$CLASSPATH:/tmp" TestLoader
rm -f /tmp/test-loader.java /tmp/TestLoader.class

echo
echo "======================================"
echo "Tests complete!"
