# JSON Configuration Examples

This directory contains example JSON configuration files for the ODE Solver Comparison Tool.

## Quick Start

1. Run the application:
   ```bash
   java org.opensourcephysics.ode.comparison.SolverComparisonApp
   ```

2. Click **"Choose Config"** and select one of these JSON files

3. Click **"Run Comparison"** to test the solvers

## Example Files

### ejs-solvers.json
Tests multiple solvers from the EJS library:
- Euler (fixed-step, 1st order)
- RK4 (fixed-step, 4th order)
- Dopri5 (adaptive, 5th order)
- Dopri853 (adaptive, 8th order)

### osp-adaptive.json
Tests the Radau5 solver from the OSP adaptive-solvers module:
- Radau5 (adaptive, 5th order implicit)

### mixed-solvers.json
Compares solvers from different sources:
- EJS Dopri5 and Dopri853
- OSP Radau5

## JSON Format

The configuration file has two main sections:

### 1. Solvers Array

Each solver requires:
- **name** (required): Simple class name (e.g., "Dopri5")
- **location** (required): Path to JAR file or compiled classes directory
- **description** (optional): Human-readable description
- **source** (optional): Label/tag for your reference

Example:
```json
{
  "name": "Dopri5",
  "location": "/path/to/ejs_lib.jar",
  "description": "Dormand-Prince 5(4) adaptive RK method",
  "source": "EJS"
}
```

### 2. Test Configuration

Parameters for the ODE test:
- **tStart**: Start time (default: 0.0)
- **tEnd**: End time (default: 10.0)
- **stepSize**: Step size for integration (default: 0.1)
- **tolerance**: Error tolerance for adaptive solvers (default: 1.0e-6)

Example:
```json
"testConfiguration": {
  "tStart": 0.0,
  "tEnd": 10.0,
  "stepSize": 0.1,
  "tolerance": 1.0e-6
}
```

## Creating Custom Configurations

1. Copy one of the example files
2. Modify the solvers array:
   - Change the `name` to match your solver class
   - Update the `location` to point to your JAR or bin directory
3. Adjust test parameters as needed
4. Save with a `.json` extension
5. Load it in the application

## How It Works

The system automatically:
1. **Loads** the solver class from the specified location
2. **Detects** whether it's an EJS or OSP solver
3. **Determines** if it's fixed-step or adaptive
4. **Configures** the appropriate adapter and wrapper
5. **Runs** the comparison and reports results

No Java code changes needed!

## Solver Detection

The system uses reflection to detect solver types:

- **EJS Solvers**: Implement `SolverEngine` interface
  - Fixed-step: No tolerance methods
  - Adaptive: Has `setTolerance()` or similar methods

- **OSP Solvers**: Extend OSP base classes
  - Adaptive: Extends `ODEAdaptiveSolver`
  - Fixed-step: Extends `ODESolver`

## Locations

Update these paths in your JSON files to match your environment:

- **EJS library**: `/storage/develop/opensourcephysics/01-ejs/EJS/bin/ejs_lib.jar`
- **OSP adaptive-solvers**: `/storage/develop/opensourcephysics/05-ode/adaptive-solvers/bin`
- **Custom solvers**: Point to your own JAR or bin directory

## Adding New Solvers

To test a new solver:

1. Compile your solver to a JAR or directory
2. Add an entry to the `solvers` array:
   ```json
   {
     "name": "YourSolver",
     "location": "/path/to/your/solver.jar",
     "description": "Your custom ODE solver"
   }
   ```
3. Run the comparison!

The system will automatically detect the solver type and integrate it properly.
