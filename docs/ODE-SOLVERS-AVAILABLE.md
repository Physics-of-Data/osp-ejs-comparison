# Complete List of ODE Solvers: EJS vs OSP

## Tested in This Project (7 solvers)

### EJS Solvers (6 tested)
1. **Euler** - 1st order explicit
2. **EulerRichardson** - 2nd order explicit
3. **RK4** - 4th order Runge-Kutta
4. **Dopri5** - Dormand-Prince 5(4), adaptive
5. **Dopri853** - Dormand-Prince 8(5,3), adaptive
6. **Radau5** - 5th order implicit Radau IIA, adaptive

### OSP Solvers (1 tested)
7. **Radau5** - 5th order implicit Radau IIA, adaptive

---

## Complete EJS Library (ejs_lib.jar)

### Package: `org.opensourcephysics.numerics.ode_solvers.rk`

#### Explicit Runge-Kutta Methods (Fixed-Step)
- **Euler** - 1st order, simplest method ✅ *tested*
- **EulerRichardson** - 2nd order ✅ *tested*
- **RK4** - 4th order classical Runge-Kutta ✅ *tested*

#### Adaptive Embedded Runge-Kutta Methods
- **Dopri5** (Dormand-Prince 5(4)) ✅ *tested*
  - 5th order accurate with 4th order error estimate
  - Efficient for non-stiff problems
  - Very popular choice

- **Dopri853** (Dormand-Prince 8(5,3)) ✅ *tested*
  - 8th order accurate
  - Higher-order for very smooth problems
  - Includes 5th and 3rd order estimates

- **BogackiShampine23** (Bogacki-Shampine 3(2))
  - 3rd order accurate with 2nd order error estimate
  - Lower order than Dopri5 but cheaper per step
  - Good for less demanding accuracy requirements

- **CashKarp45** (Cash-Karp 5(4))
  - 5th order accurate
  - Alternative to Dopri5
  - Different error coefficients

- **Fehlberg78** (Fehlberg 7(8))
  - 7th/8th order accurate
  - High-order method
  - For very high accuracy requirements

- **Fehlberg8**
  - 8th order variant
  - Very high accuracy

#### Implicit Runge-Kutta Methods (for Stiff Problems)
- **Radau5** - 5th order implicit Radau IIA ✅ *tested*
  - L-stable implicit method
  - Excellent for stiff problems
  - Requires solving nonlinear equations at each step

- **Radau5Light** - Lightweight version of Radau5
  - Simplified implementation
  - Fewer features but faster

- **Radau5Adaptive** - Enhanced version
  - Additional adaptive features
  - More sophisticated step control

### Other EJS Packages

#### Package: `org.opensourcephysics.numerics.rk`
Mirror implementations of the above solvers with slightly different interfaces:
- Euler
- Dopri5
- Radau5 (and variants)

#### Special Purpose
- **DelayDifferentialEquation** - For DDEs (Delay Differential Equations)
- **SolverEngineDiscreteTime** - For discrete-time systems
- **EjsS_ODE** - EJS Studio integration

---

## Complete OSP Library (core-solvers)

### Package: `org.opensourcephysics.ode`

#### Explicit Methods
- **Dopri5** - Dormand-Prince 5(4), adaptive
  - OSP implementation
  - May have different tuning than EJS version

- **Dopri853** - Dormand-Prince 8(5,3), adaptive
  - OSP implementation
  - High-order adaptive

- **ExplicitRKSolver** - Base class for explicit RK methods
  - Framework for implementing custom RK methods

#### Implicit Methods
- **Radau5** - 5th order implicit Radau IIA ✅ *tested*
  - OSP's flagship stiff solver
  - Highly optimized implementation
  - Different step control than EJS version

### Subpackage: `org.opensourcephysics.ode.IRK`
Advanced implicit Runge-Kutta implementations:

- **Radau5** - Main implementation (same as above)
- **Radau5Light** - Simplified version
- **Radau5Adaptive** - Enhanced adaptive version

#### Support Classes
- **ODEInterpolationSolver** - Provides dense output (interpolation between steps)
- **ODEInterpolator** - Interface for interpolation
- **MultistepSolvers** - Base for multistep methods (Adams, BDF, etc.)

---

## Comparison: EJS vs OSP

### Solvers in Both Libraries

| Solver | EJS Package | OSP Package | Notes |
|--------|-------------|-------------|-------|
| **Dopri5** | `numerics.ode_solvers.rk.Dopri5` | `ode.Dopri5` | Different implementations |
| **Dopri853** | `numerics.ode_solvers.rk.Dopri853` | `ode.Dopri853` | Different implementations |
| **Radau5** | `numerics.ode_solvers.rk.Radau5` | `ode.Radau5` | Significantly different! (see DATA.md) |

### Unique to EJS
- Euler (1st order)
- EulerRichardson (2nd order)
- RK4 (4th order)
- BogackiShampine23 (3rd order adaptive)
- CashKarp45 (5th order adaptive)
- Fehlberg78 (7th/8th order adaptive)
- Fehlberg8 (8th order)
- Radau5Light (simplified implicit)

### Unique to OSP
- ExplicitRKSolver (base class for custom RK methods)
- MultistepSolvers (Adams, BDF methods)
- Advanced interpolation framework

---

## Not Tested But Available

### EJS Additional Solvers (12 not tested)
1. BogackiShampine23 - 3rd order adaptive
2. CashKarp45 - 5th order adaptive
3. Fehlberg78 - 7th/8th order adaptive
4. Fehlberg8 - 8th order
5. Radau5Light - Lightweight implicit
6. Radau5Adaptive - Enhanced implicit
7-12. Variants in `numerics.rk` package

### OSP Additional Solvers (2 not tested)
1. Dopri5 (OSP version)
2. Dopri853 (OSP version)

---

## Recommendations for Future Testing

### High Priority (Would Add Value)
1. **BogackiShampine23** (EJS) - 3rd order adaptive, good for comparison
2. **CashKarp45** (EJS) - Another 5th order method to compare against Dopri5
3. **Fehlberg78** (EJS) - Very high-order method
4. **OSP-Dopri5** - Compare against EJS-Dopri5
5. **OSP-Dopri853** - Compare against EJS-Dopri853

### Medium Priority
6. **Radau5Light** (EJS) - Compare lightweight vs full implementation
7. **Fehlberg8** (EJS) - Ultra-high order

### Low Priority (Special Purpose)
- DelayDifferentialEquation solvers (for DDEs only)
- Discrete-time solvers (for discrete systems)

---

## Summary Statistics

### Total Available Solvers

| Library | Explicit | Implicit | Adaptive | Fixed | Total |
|---------|----------|----------|----------|-------|-------|
| **EJS** | ~6 | ~3 | ~9 | ~3 | ~12 |
| **OSP** | ~3 | ~3 | ~5 | ~1 | ~6 |
| **Total Unique** | ~7 | ~3 | ~10 | ~3 | ~15 |

### Tested Coverage
- **Tested:** 7 solvers (47% of unique solvers)
- **Untested:** 8-10 additional solvers available
- **Coverage:** Good representation of major solver types

---

## References

### EJS Solver Documentation
- Package: `org.opensourcephysics.numerics.ode_solvers.rk`
- Alternative package: `org.opensourcephysics.numerics.rk`
- Jar file: `ejs_lib.jar`

### OSP Solver Documentation
- Package: `org.opensourcephysics.ode`
- Subpackage: `org.opensourcephysics.ode.IRK`
- Module: `core-solvers`

### Standard References
- Hairer, Nørsett, Wanner (1993): "Solving Ordinary Differential Equations I: Nonstiff Problems"
- Hairer, Wanner (1996): "Solving Ordinary Differential Equations II: Stiff and Differential-Algebraic Problems"

---

*Document generated from JAR file inspection and source code analysis*
*Last updated: 2024-12-06*
