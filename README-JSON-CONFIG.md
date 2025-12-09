# ODE Solver Comparison - JSON Configuration System

This is an enhanced version of the ODE Solver Comparison tool that uses **JSON configuration files** instead of hardcoded solver lists.

## What's New

### User-Friendly Configuration
- No Java code changes needed to test different solvers
- Simple JSON files specify which solvers to test
- GUI file picker for selecting configurations
- Automatic solver type detection

### Dynamic Class Loading
- Load solvers from any JAR file or directory
- Mix solvers from different sources (EJS, OSP, custom)
- Automatic detection of solver capabilities

### Intelligent Integration
- Automatically detects EJS vs OSP solvers
- Determines fixed-step vs adaptive solvers
- Applies correct adapters and wrappers
- No manual configuration required

## Quick Start

### 1. Run the Application

```bash
java org.opensourcephysics.ode.comparison.SolverComparisonApp
```

### 2. Select a Configuration

Click **"Choose Config"** and select a JSON file from `config-examples/`:
- `ejs-solvers.json` - Test EJS solvers
- `osp-adaptive.json` - Test OSP Radau5
- `mixed-solvers.json` - Compare solvers from both sources

The Input Parameters panel will show:
- **Config Name** (read-only) - Loaded configuration filename
- **Solver Count** (read-only) - Number of solvers from JSON
- **Run Status** (read-only) - Current execution status
- **Start Time** (editable) - Simulation start time
- **End Time** (editable) - Simulation end time
- **Step Size** (editable) - Integration step size
- **Tolerance** (editable) - Error tolerance
- **SPD** (editable) - Steps per display

### 3. Modify Parameters (Optional)

You can modify any of the editable parameters before running. The comparison will use your modified values instead of the JSON defaults.

### 4. Run the Comparison

Click **"Run Comparison"** to execute the tests and view results. The results dialog shows:
- Configuration used (start/end time, step size, tolerance)
- List of solvers tested
- Detailed error statistics for each solver

## JSON Configuration Format

```json
{
  "solvers": [
    {
      "name": "Dopri5",
      "location": "/path/to/ejs_lib.jar",
      "description": "Dormand-Prince 5(4) adaptive RK method",
      "source": "EJS"
    }
  ],
  "testConfiguration": {
    "tStart": 0.0,
    "tEnd": 10.0,
    "stepSize": 0.1,
    "tolerance": 1.0e-6
  }
}
```

### Required Fields
- `name`: Simple class name (e.g., "Dopri5", "Radau5")
- `location`: Path to JAR or compiled classes directory

### Optional Fields
- `description`: Human-readable description
- `source`: Label for your reference (e.g., "EJS", "adaptive-solvers")

## Architecture

### Core Components

1. **DynamicClassLoader** - Loads classes from JARs/directories at runtime
2. **SolverIntrospector** - Detects solver type using reflection
3. **SolverInfo** - Metadata about loaded solvers
4. **ConfigParser** - Parses and validates JSON configs
5. **SolverComparison** - Runs comparisons with dynamic solvers
6. **SolverComparisonApp** - GUI application with file picker

### Solver Type Detection

The system automatically identifies:

**EJS Solvers** (implement `SolverEngine`):
- Fixed-step: No tolerance-related methods
- Adaptive: Has `setTolerance()`, `getTolerance()`, etc.
- Uses `InterpolatorEventSolver` wrapper + `ODETestAdapterEjs`

**OSP Solvers**:
- Adaptive: Extends `ODEAdaptiveSolver`
- Fixed-step: Extends `ODESolver`
- Uses `ODETest` directly

## Benefits

### For Users
- Test solvers without writing code
- Easy to switch between different solver sets
- Share configurations via JSON files
- No recompilation needed

### For Developers
- Add new solvers without touching Java code
- Test custom solvers alongside standard ones
- Flexible configuration management
- Clear separation of config and code

## File Structure

```
osp-ejs-comparison-json-config/
├── src/org/opensourcephysics/ode/comparison/
│   ├── SolverComparisonApp.java       # Main GUI application
│   ├── SolverComparison.java          # Refactored comparison engine
│   ├── DynamicClassLoader.java        # Runtime class loading
│   ├── SolverIntrospector.java        # Solver type detection
│   ├── SolverInfo.java                # Solver metadata
│   ├── ConfigParser.java              # JSON parsing
│   ├── TestConfig.java                # Config data structure
│   ├── SolverConfig.java              # Solver config data
│   └── [existing files]               # ODETest, adapters, etc.
│
└── config-examples/
    ├── README.md                      # Configuration guide
    ├── ejs-solvers.json               # EJS solvers example
    ├── osp-adaptive.json              # OSP solver example
    └── mixed-solvers.json             # Mixed sources example
```

## Creating Custom Configurations

1. Start with an example config
2. Modify the `solvers` array:
   - Set `name` to your solver's class name
   - Set `location` to your JAR or bin directory
3. Adjust test parameters if needed
4. Save as `my-config.json`
5. Load in the app and run!

## Implementation Notes

### Backward Compatibility
The refactored `SolverComparison` class maintains backward compatibility:
```java
// New way (JSON config)
TestConfig config = ConfigParser.parse("config.json");
SolverComparison comparison = new SolverComparison(config);

// Old way (still works)
SolverComparison comparison = new SolverComparison(0, 10, 0.1, 1e-6);
```

### Reflection & Class Loading
- Uses `URLClassLoader` for dynamic JAR loading
- Reflection for class instantiation and type checking
- Searches for classes by simple name within locations

### Error Handling
- Validates JSON structure and required fields
- Graceful failure if solver can't be loaded
- Detailed error messages with stack traces

## Examples

See `config-examples/` directory for:
- EJS fixed-step and adaptive solvers
- OSP adaptive solvers
- Mixed configurations
- Detailed usage instructions

## Future Enhancements

Potential additions:
- Support for custom ODE test problems in JSON
- Configurable output formats (CSV, charts)
- Batch processing of multiple configs
- Performance benchmarking metrics
- Graphical results visualization

## Comparison with Original

| Feature | Original | JSON-Config |
|---------|----------|-------------|
| Solver Selection | Hardcoded in Java | JSON configuration |
| Adding Solvers | Edit & recompile | Edit JSON file |
| Configuration UI | None | GUI file picker |
| Solver Detection | Manual typing | Automatic introspection |
| Flexibility | Limited | Highly flexible |

## Dependencies

- OSP core libraries (osp.jar)
- EJS libraries (ejs_lib.jar) - optional, for EJS solvers
- org.json library for JSON parsing
- Java 11 or higher

## License

Open Source Physics (GPL)

See individual source files for full license text.
