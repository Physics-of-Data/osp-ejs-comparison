# OSP vs EJS ODE Solvers Comparison

A comprehensive comparison tool for evaluating ODE solvers from two different implementations: Open Source Physics (OSP) adaptive-solvers and Easy Java Simulations (EJS) numerical library.

## Overview

This project compares the accuracy and performance of various ODE (Ordinary Differential Equation) solvers by running them on a standard test problem and measuring their numerical errors.

### Test Problem

**Differential Equation:** `dy/dt = -y`
**Initial Condition:** `y(0) = 5.0`
**Exact Solution:** `y(t) = 5 * e^(-t)`
**Time Range:** t ∈ [0, 5]
**Step Size:** 0.1 (for fixed-step solvers)
**Tolerance:** 1.0e-6 (for adaptive solvers)

## Applications

This tool is valuable for:

### 1. **Solver Selection**
- Compare multiple ODE solvers on your specific problem type
- Identify the most accurate solver for your accuracy requirements
- Find the most efficient solver for real-time or resource-constrained applications
- Choose between fixed-step and adaptive-step methods based on data

### 2. **Educational Purposes**
- Demonstrate numerical convergence and order of accuracy
- Visualize how different methods handle the same problem
- Teach differences between explicit and implicit methods
- Show the trade-offs between accuracy and computational cost

### 3. **Library Evaluation**
- Benchmark OSP vs EJS solver implementations
- Compare different implementations of the same algorithm (e.g., Radau5)
- Evaluate library performance before committing to a framework
- Assess solver reliability and robustness

### 4. **Algorithm Validation**
- Verify solver implementations against analytical solutions
- Test numerical stability on known test problems
- Validate custom ODE solver implementations
- Quality assurance for numerical simulation software

### 5. **Performance Analysis**
- Measure computational efficiency (steps required vs accuracy achieved)
- Profile solver performance for optimization
- Determine optimal step size or tolerance settings
- Evaluate adaptive stepping strategies

### 6. **Research and Development**
- Generate data for numerical methods research
- Compare new solver implementations against established methods
- Create publication-quality accuracy plots
- Document solver behavior for technical reports

### 7. **Production System Planning**
- Select appropriate solvers for production simulations
- Establish accuracy baselines for quality control
- Determine computational budgets for different accuracy targets
- Plan deployment strategies based on solver characteristics

## Solvers Tested

### EJS Solvers (6 solvers from ejs_lib.jar)

**Fixed-Step Solvers:**
1. **EJS-Euler** - First-order Euler method
2. **EJS-EulerRichardson** - Second-order method
3. **EJS-RK4** - Fourth-order Runge-Kutta method

**Adaptive-Step Solvers:**
4. **EJS-Dopri5** - Dormand-Prince 5(4) method
5. **EJS-Dopri853** - Dormand-Prince 8(5,3) method
6. **EJS-Radau5** - Fifth-order implicit Radau IIA method

### OSP Solvers (1 solver from adaptive-solvers)

7. **OSP-Radau5** - Fifth-order implicit Radau IIA method from OSP adaptive-solvers library

## Project Structure

```
osp-ejs-comparison/
├── src/
│   └── org/opensourcephysics/ode/comparison/
│       ├── ComparisonApp.java       # Main application
│       ├── SolverComparison.java    # Core comparison logic
│       ├── ComparisonResult.java    # Data structure for results
│       ├── ODETest.java             # Test ODE interface
│       ├── ODETestAdapterEjs.java   # Adapter for EJS solvers
│       ├── CSVWriter.java           # CSV output generation
│       └── ErrorPlotter.java        # Visualization of results
│
├── build/                            # Compiled classes
├── results/
│   └── solver_comparison.csv        # Output data
│
├── README.md                        # This file
├── DATA.md                          # Analysis report
└── osp-ejs-comparison.iml          # IntelliJ IDEA module file
```

## Dependencies

### Libraries
- **osp.jar** - Open Source Physics core library
  - Location: `/storage/develop/opensourcephysics/00-core/osp.jar`
  - Provides: Display framework, plotting utilities

- **ejs_lib.jar** - Easy Java Simulations library
  - Location: `/storage/develop/opensourcephysics/01-ejs/EJS/bin/ejs_lib.jar`
  - Provides: EJS ODE solvers (Euler, RK4, Dopri5, Dopri853, Radau5, etc.)

### Modules
- **adaptive-solvers** - OSP ODE solvers module
  - Location: `/storage/develop/opensourcephysics/05-ode/adaptive-solvers`
  - Provides: OSP Radau5 solver implementation

## How It Works

### 1. Solver Execution

Each solver is run on the test ODE with the following process:

```java
// For each solver:
1. Initialize solver with ODE and initial conditions
2. Set step size (fixed-step) or tolerance (adaptive)
3. Step through time range [0, 5]
4. Record: time, numerical solution, exact solution
5. Calculate errors at each step
```

### 2. Error Calculation

At each time step `t`, two types of errors are computed:

**Absolute Error:**
```
abs_error = numerical_solution(t) - exact_solution(t)
```

**Relative Error:**
```
rel_error = abs_error / exact_solution(t)
```

Where:
- `numerical_solution(t)` = solver's computed value at time t
- `exact_solution(t)` = 5 * e^(-t) (analytical solution)

### 3. Data Generation

Results are saved to `results/solver_comparison.csv` with the following format:

```csv
solver,time,numerical,exact,abs_error,rel_error
EJS-Euler,0.1,4.500000,4.524187,-0.024187,-0.005346
...
```

Each row contains:
- **solver**: Name of the solver
- **time**: Time point
- **numerical**: Numerical solution value
- **exact**: Exact solution value
- **abs_error**: Absolute error (numerical - exact)
- **rel_error**: Relative error (abs_error / exact)

### 4. Data Visualization

Two interactive plots are generated using OSP's plotting framework:

#### Plot 1: Absolute Error vs Time
- X-axis: Time (0 to 5)
- Y-axis: Absolute Error (log scale)
- Shows how each solver's absolute error evolves over time

#### Plot 2: Relative Error vs Time
- X-axis: Time (0 to 5)
- Y-axis: Relative Error (log scale)
- Shows percentage accuracy of each solver

Each solver is color-coded for easy identification across both plots.

### 5. Console Output

Statistical summary is printed to console:

```
EJS-Euler Statistics:
  Max Absolute Error: 9.60e-02
  Avg Absolute Error: 4.82e-02
  Max Relative Error: 2.31e-01
  Avg Relative Error: 1.15e-01
  Steps: 51
```

## Building and Running

### Prerequisites
- Java 11 or higher
- IntelliJ IDEA (or any Java IDE)
- Dependencies: osp.jar, ejs_lib.jar, adaptive-solvers module

### IntelliJ IDEA Setup

See `/storage/develop/opensourcephysics/BUILD-PROJECTS-IDEA.md` for detailed instructions.

**Quick Setup:**
1. File → Open → Select this directory
2. File → Project Structure → Modules
3. Import adaptive-solvers as module
4. Add module dependency: adaptive-solvers
5. Libraries should include: osp, ejs_lib
6. Build → Rebuild Project

### Command Line

```bash
# Compile
javac -cp osp.jar:ejs_lib.jar:adaptive-solvers/build \
  -d build \
  src/org/opensourcephysics/ode/comparison/*.java

# Run
java -cp osp.jar:ejs_lib.jar:adaptive-solvers/build:build \
  org.opensourcephysics.ode.comparison.ComparisonApp
```

## Output

The application generates:

1. **CSV File:** `results/solver_comparison.csv`
   - High-precision numerical data (15 decimal places)
   - Ready for further analysis in spreadsheets or scientific tools

2. **Interactive Plots:** Two windows showing error visualization
   - Absolute error plot (log scale)
   - Relative error plot (log scale)

3. **Console Statistics:** Summary of solver performance
   - Maximum and average errors
   - Step counts
   - Formatted scientific notation

## Key Features

✅ **Multiple Solver Types** - Tests both fixed-step and adaptive methods
✅ **Cross-Library Comparison** - Compares EJS and OSP implementations
✅ **Comprehensive Error Analysis** - Both absolute and relative errors
✅ **High-Precision Output** - 15 decimal places for numerical accuracy
✅ **Visual Comparison** - Interactive log-scale plots
✅ **CSV Export** - Machine-readable data format
✅ **Statistical Summary** - Console output with key metrics

## Implementation Details

### Adapter Pattern

The `ODETestAdapterEjs` class adapts the EJS solver interface to work with the test framework:

```java
// EJS solvers use different interface than OSP
// Adapter bridges the gap
public class ODETestAdapterEjs implements ODETest {
    private InterpolatorEventSolver solver;
    // ... adapter methods
}
```

### Data Collection

Results are collected in `ComparisonResult` objects:

```java
public class ComparisonResult {
    double time;
    double numerical;
    double exact;
    double absError;
    double relError;
}
```

### CSV Writing

High-precision output ensures numerical accuracy:

```java
// 15 decimal places for scientific precision
pw.printf("%.15e,%.15e,%.15e,%.15e,%.15e%n",
    result.time, result.numerical, result.exact,
    result.absError, result.relError);
```

## Analysis

See `DATA.md` for detailed analysis of results, including:
- Solver accuracy rankings
- Performance comparisons
- Efficiency analysis (accuracy per step)
- Recommendations for different use cases

## Credits

- **Open Source Physics (OSP)** - Core library and display framework
- **Easy Java Simulations (EJS)** - Numerical solver library
- **OSP Core-Solvers** - Custom ODE solver implementations

## License

This project is part of the Open Source Physics project ecosystem.

---

## JSON-Based Configuration System (NEW!)

This enhanced version allows testing **any solver from any source** using simple JSON configuration files - no code changes required!

### Quick Start

```bash
java -cp "bin:lib/json.jar:..." \
  org.opensourcephysics.ode.comparison.SolverComparisonApp
```

1. Click **"Choose Config"**
2. Select a JSON file (see `config-examples/`)
3. Click **"Run Comparison"**
4. View detailed error statistics!

### JSON Configuration Format

```json
{
  "solvers": [
    {
      "name": "Dopri5",
      "location": "/path/to/ejs_lib.jar",
      "description": "EJS-Dopri5",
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

### System Architecture

**Core Components:**
- `DynamicClassLoader` - Loads classes from JARs/directories at runtime
- `SolverIntrospector` - Auto-detects solver type using reflection
- `SolverInfo` - Metadata about loaded solvers
- `ConfigParser` - JSON parsing and validation
- `SolverComparisonApp` - GUI with file picker

**How It Works:**
1. Load solver class from specified JAR/directory
2. Introspect to determine type (EJS vs OSP, fixed-step vs adaptive)
3. Apply appropriate integration method automatically
4. Run comparison and display comprehensive statistics

### Learnings and Discoveries

#### 1. **Package Structure Matters**
- **Discovery:** EJS library has solvers in TWO different packages:
  - `org.opensourcephysics.numerics.rk.*` - Uses ODE constructor, doesn't implement `SolverEngine`
  - `org.opensourcephysics.numerics.ode_solvers.rk.*` - No-arg constructor, implements `SolverEngine` ✓
- **Solution:** DynamicClassLoader prioritizes `ode_solvers` package
- **Learning:** Always check for multiple implementations with same name in large JARs

#### 2. **Constructor Signatures Vary by Package**
- **Discovery:**
  - `numerics.rk.Dopri5` requires `new Dopri5(ODE ode)` constructor
  - `ode_solvers.rk.Dopri5` uses `new Dopri5()` no-arg constructor
- **Solution:** Use no-arg constructor for `ode_solvers` package
- **Learning:** Different packages = different APIs, even for "same" solver

#### 3. **Unique Display Names Required**
- **Problem:** Testing multiple Dopri5 implementations caused name collisions in results map
- **Solution:** Use JSON `description` field as unique display name
- **Learning:** When comparing multiple implementations, user-provided labels essential

#### 4. **Introspection Works Well**
- **Success:** Reflection-based type detection (checking interfaces/superclasses) works reliably
- **Checks:**
  - `ODEAdaptiveSolver.class.isAssignableFrom(clazz)` → OSP adaptive
  - `implementsInterface(clazz, "...SolverEngine")` → EJS solver
  - `hasAdaptiveMethods(clazz)` → Adaptive vs fixed-step
- **Learning:** Java reflection enables powerful dynamic behavior

#### 5. **Solver Performance Varies Significantly**
- **Discovery:** Same algorithm (Dopri5) from different sources shows different behavior:
  - OSP-Dopri5: 33 steps, errors 10⁻⁸ to 10⁻¹⁰
  - EJS-Dopri5: 101 steps, errors 10⁻⁷ to 10⁻¹¹
  - adaptive-solvers Dopri5: 32 steps, errors 10⁻⁷ to 10⁻¹³
- **Learning:** Implementation details matter! Not all "Dopri5" solvers are equal

#### 6. **Adaptive Solvers Take Variable Steps**
- **Observation:** Different step counts for same problem with same tolerance
  - Higher-order methods (Dopri853) take fewer steps than lower-order (Dopri5)
  - Same tolerance doesn't mean same step count
- **Learning:** Step count reflects solver efficiency AND accuracy order

#### 7. **Error Statistics Need Context**
- **Enhancement:** Added both absolute AND relative errors with Max/Avg/Min
- **Why:**
  - Absolute error alone misleading when solution magnitude changes
  - Relative error shows percentage accuracy
  - Min/Max/Avg reveals error distribution pattern
- **Learning:** Comprehensive statistics > single metric

#### 8. **JSON Simplicity Beats Java Configuration**
- **Win:** Users can test new solvers by editing JSON instead of recompiling
- **Benefit:** Faster iteration, non-programmers can configure tests
- **Trade-off:** More complex introspection code, but worth it
- **Learning:** Configuration as data > configuration as code

#### 9. **OSP Framework Patterns**
- **Learned:**
  - `OSPControl.createApp(app)` for GUI applications
  - `OSPRuntime.getChooser()` for file selection
  - `control.println()` for message box output
  - `control.getMainFrame().setSize()` for window sizing
- **Pattern:** OSP provides clean separation between app logic and UI

#### 10. **Class Loading from Directories vs JARs**
- **Challenge:** Different approaches needed:
  - JAR files: Use `JarFile` and enumerate entries
  - Directories: Recursive file traversal
- **Solution:** Unified interface with separate implementations
- **Learning:** Abstract the search, specialize the implementation

### Enhanced Features

✅ **Comprehensive Error Statistics**
```
Solver-Name:
  Steps: 32
  Absolute Error   Max: 1.682663e-07   Avg: 1.042598e-07   Min: 2.584599e-13
  Relative Error   Max: 8.194145e-04   Avg: 4.320123e-05   Min: 5.293852e-14
```

✅ **Clear Processing Labels**
```
--- Processing: Dopri5 (EJS-Dopri5) ---
--- Processing: Dopri5 (adaptive-Dopri5) ---
```

✅ **No Code Changes Needed** - Just edit JSON and reload!

### Example Configurations

See `config-examples/` directory:
- `ejs-solvers.json` - Test EJS solvers
- `osp-adaptive.json` - Test OSP solvers
- `mixed-solvers.json` - Compare across libraries
- `dopri5-all.json` - Compare 3 Dopri5 implementations

### Future Enhancements

Potential additions:
- Custom ODE test problems in JSON
- CSV export of results
- Graphical plotting of errors
- Batch processing multiple configs
- Performance benchmarking metrics

---

## References

For more information about ODE solvers and numerical methods:
- Hairer, E., Nørsett, S. P., & Wanner, G. (1993). *Solving Ordinary Differential Equations I*
- Hairer, E., & Wanner, G. (1996). *Solving Ordinary Differential Equations II*
