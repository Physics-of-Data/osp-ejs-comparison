# Complete ODE Solvers Inventory - All Three Sources

## Executive Summary

**Three independent sources of ODE solvers:**
1. **osp.jar** - 7 solvers
2. **ejs_lib.jar** - 13 solvers
3. **core-solvers** - 6 solvers

**Total: ~20+ unique solver implementations**
**Tested in this project: 7 solvers (35% coverage)**

---

## Source 1: osp.jar (Open Source Physics Core Library)

**Location:** `/storage/develop/opensourcephysics/00-core/osp.jar`
**Package:** `org.opensourcephysics.numerics`

### Solvers (7 total)

#### Explicit Runge-Kutta
1. **Butcher5** - 5th order Runge-Kutta
2. **CashKarp45** - Cash-Karp 4/5 embedded method
3. **DormandPrince45** - Dormand-Prince 4/5 (similar to Dopri5)
4. **EulerRichardson** - 2nd order method

#### Multistep Methods
5. **Adams5** - 5th order Adams-Bashforth-Moulton

#### Symplectic Integrators
6. **LeapFrog** - 2nd order symplectic (for Hamiltonian systems)
7. **Verlet** - 2nd order symplectic (for molecular dynamics)

### Status
- **Tested:** 0 solvers ❌
- **Available for testing:** All 7 ✅

---

## Source 2: ejs_lib.jar (Easy Java Simulations Library)

**Location:** `/storage/develop/opensourcephysics/01-ejs/EJS/bin/ejs_lib.jar`
**Package:** `org.opensourcephysics.numerics.ode_solvers.rk`

### Main Solvers (10 total)

#### Fixed-Step Explicit Methods
1. **Euler** - 1st order ✅ *tested*
2. **EulerRichardson** - 2nd order ✅ *tested*
3. **RK4** - 4th order classical Runge-Kutta ✅ *tested*

#### Adaptive Embedded Runge-Kutta Methods
4. **Dopri5** - Dormand-Prince 5(4) ✅ *tested*
5. **Dopri853** - Dormand-Prince 8(5,3) ✅ *tested*
6. **BogackiShampine23** - Bogacki-Shampine 3(2)
7. **CashKarp45** - Cash-Karp 5(4)
8. **Fehlberg78** - Fehlberg 7(8)
9. **Fehlberg8** - Fehlberg 8th order
10. **Radau5** - 5th order implicit Radau IIA ✅ *tested*

### IRK Subpackage (3 additional)
**Package:** `org.opensourcephysics.numerics.ode_solvers.rk.irk`

11. **Radau5** - Main implicit implementation (may duplicate above)
12. **Radau5Light** - Lightweight version
13. **Radau5Adaptive** - Enhanced adaptive version

### Status
- **Tested:** 6 solvers ✅
- **Available but untested:** 7 solvers
- **Coverage:** 46%

---

## Source 3: core-solvers (OSP ODE Solvers Module)

**Location:** `/storage/develop/opensourcephysics/05-ode/core-solvers`
**Package:** `org.opensourcephysics.ode`

### Main Solvers (4 total)

#### Explicit Runge-Kutta
1. **Dopri5** - Dormand-Prince 5(4), OSP implementation
2. **Dopri853** - Dormand-Prince 8(5,3), OSP implementation
3. **ExplicitRKSolver** - Base class for explicit RK methods

#### Implicit Methods
4. **Radau5** - 5th order implicit Radau IIA ✅ *tested*

### IRK Subpackage (2 additional)
**Package:** `org.opensourcephysics.ode.IRK`

5. **Radau5Light** - Simplified version
6. **Radau5Adaptive** - Enhanced adaptive version

### Support Classes
- **MultistepSolvers** - Framework for multistep methods
- **ODEInterpolationSolver** - Dense output support
- **ODEInterpolator** - Interpolation interface

### Status
- **Tested:** 1 solver (Radau5) ✅
- **Available but untested:** 5 solvers
- **Coverage:** 17%

---

## Complete Comparison Table

| Solver Name | osp.jar | ejs_lib.jar | core-solvers | Tested? |
|-------------|---------|-------------|--------------|---------|
| **Euler** | ❌ | ✅ | ❌ | ✅ EJS |
| **EulerRichardson** | ✅ | ✅ | ❌ | ✅ EJS |
| **RK4** | ❌ | ✅ | ❌ | ✅ EJS |
| **BogackiShampine23** | ❌ | ✅ | ❌ | ❌ |
| **Butcher5** | ✅ | ❌ | ❌ | ❌ |
| **CashKarp45** | ✅ | ✅ | ❌ | ❌ |
| **Dopri5 / DormandPrince45** | ✅ (as DP45) | ✅ | ✅ | ✅ EJS |
| **Dopri853** | ❌ | ✅ | ✅ | ✅ EJS |
| **Fehlberg78** | ❌ | ✅ | ❌ | ❌ |
| **Fehlberg8** | ❌ | ✅ | ❌ | ❌ |
| **Radau5** | ❌ | ✅ | ✅ | ✅ Both! |
| **Radau5Light** | ❌ | ✅ | ✅ | ❌ |
| **Radau5Adaptive** | ❌ | ✅ | ✅ | ❌ |
| **Adams5** | ✅ | ❌ | ❌ | ❌ |
| **LeapFrog** | ✅ | ❌ | ❌ | ❌ |
| **Verlet** | ✅ | ❌ | ❌ | ❌ |
| **ExplicitRKSolver** | ❌ | ❌ | ✅ | ❌ |

---

## What Was Tested

### From ejs_lib.jar (6 solvers)
1. EJS-Euler
2. EJS-EulerRichardson
3. EJS-RK4
4. EJS-Dopri5
5. EJS-Dopri853
6. EJS-Radau5

### From core-solvers (1 solver)
7. OSP-Radau5

### From osp.jar (0 solvers)
None tested! ❌

---

## Coverage Analysis

| Source | Total Solvers | Tested | Untested | Coverage |
|--------|---------------|--------|----------|----------|
| **osp.jar** | 7 | 0 | 7 | 0% |
| **ejs_lib.jar** | 13 | 6 | 7 | 46% |
| **core-solvers** | 6 | 1 | 5 | 17% |
| **TOTAL** | 26 | 7 | 19 | **27%** |

---

## Unique Solvers by Type

### Explicit Fixed-Step (6 unique)
- Euler (EJS)
- EulerRichardson (osp.jar, EJS)
- RK4 (EJS)
- Butcher5 (osp.jar)
- LeapFrog (osp.jar)
- Verlet (osp.jar)

### Adaptive Embedded RK (9 unique)
- BogackiShampine23 (EJS) - 3rd order
- Dopri5/DormandPrince45 (all 3 sources) - 5th order
- Dopri853 (EJS, core-solvers) - 8th order
- CashKarp45 (osp.jar, EJS) - 5th order
- Fehlberg78 (EJS) - 7th/8th order
- Fehlberg8 (EJS) - 8th order

### Implicit Methods (3 unique)
- Radau5 (EJS, core-solvers)
- Radau5Light (EJS, core-solvers)
- Radau5Adaptive (EJS, core-solvers)

### Multistep (1 unique)
- Adams5 (osp.jar)

### Symplectic (2 unique)
- LeapFrog (osp.jar)
- Verlet (osp.jar)

**Total Unique Implementations: ~20 distinct solvers**

---

## Recommendations for Additional Testing

### High Priority (Should Test Next)

#### From osp.jar:
1. **Adams5** - Only multistep method available
2. **Butcher5** - 5th order RK to compare with Dopri5
3. **LeapFrog** - Symplectic integrator (good for Hamiltonian systems)
4. **Verlet** - Symplectic integrator (standard for molecular dynamics)

#### From ejs_lib.jar:
5. **BogackiShampine23** - 3rd order adaptive
6. **CashKarp45** - Alternative 5th order method
7. **Fehlberg78** - Very high order (7/8)

#### From core-solvers:
8. **Dopri5** (OSP version) - Compare against EJS-Dopri5
9. **Dopri853** (OSP version) - Compare against EJS-Dopri853

### Medium Priority
- Fehlberg8 (EJS)
- Radau5Light (both sources)
- Radau5Adaptive (both sources)

### Special Interest
- **Symplectic integrators** (LeapFrog, Verlet) - For Hamiltonian/conservative systems
- **Multistep** (Adams5) - For very smooth problems where startup cost is acceptable

---

## Overlapping Implementations

### Solvers Available in Multiple Sources

#### EulerRichardson
- osp.jar: `org.opensourcephysics.numerics.EulerRichardson`
- ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.EulerRichardson`

#### CashKarp45
- osp.jar: `org.opensourcephysics.numerics.CashKarp45`
- ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.CashKarp45`

#### Dopri5 / DormandPrince45
- osp.jar: `org.opensourcephysics.numerics.DormandPrince45`
- ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.Dopri5`
- core-solvers: `org.opensourcephysics.ode.Dopri5`

#### Dopri853
- ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.Dopri853`
- core-solvers: `org.opensourcephysics.ode.Dopri853`

#### Radau5 (all variants)
- ejs_lib.jar: Multiple versions
- core-solvers: Multiple versions

**This creates opportunities for cross-implementation comparison!**

---

## Summary Statistics

- **Total solver implementations across all sources:** 26
- **Unique solver algorithms:** ~20
- **Tested:** 7 (27% coverage)
- **Untested:** 19 (73% remaining)
- **Sources with overlap:** 3 algorithms have 2+ implementations
- **Unique to osp.jar:** Adams5, Butcher5, LeapFrog, Verlet
- **Unique to ejs_lib.jar:** Euler, RK4, BogackiShampine23, Fehlberg78/8
- **Unique to core-solvers:** ExplicitRKSolver

---

## Clarification on Project Results

### What "6 from EJS, 1 from OSP" Means

In the DATA.md report:
- **"6 from EJS"** = 6 solvers from **ejs_lib.jar** (not all 13 available!)
- **"1 from OSP"** = 1 solver from **core-solvers** (not from osp.jar!)

### What Was NOT Tested
- **0 solvers from osp.jar** (despite having 7 available)
- **7 solvers from ejs_lib.jar** (47% untested)
- **5 solvers from core-solvers** (83% untested)

---

## Future Expansion Opportunities

### Comprehensive Comparison (Phase 2)
Test ALL 26 solver implementations on the same problem to create a complete accuracy and efficiency matrix.

### Cross-Implementation Comparison (Phase 3)
For overlapping solvers (EulerRichardson, CashKarp45, Dopri5, Dopri853, Radau5), compare:
- Accuracy differences
- Step size control strategies
- Computational efficiency
- Implementation quality

### Specialized Testing (Phase 4)
- **Stiff problems** - Test implicit methods (Radau5 variants)
- **Hamiltonian systems** - Test symplectic integrators (LeapFrog, Verlet)
- **Smooth problems** - Test high-order methods (Fehlberg78, Dopri853)
- **Long-term integration** - Test multistep methods (Adams5)

---

*Document created: 2024-12-06*
*Comprehensive inventory of ALL ODE solvers from all three sources*
