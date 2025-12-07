# Complete ODE Solvers Inventory - All Four Sources

## Executive Summary

**FOUR independent sources of ODE solvers:**
1. **osp.jar** - 16 solvers (compiled JAR)
2. **ejs_lib.jar** - 13 solvers (compiled JAR)
3. **core-solvers** - 6 solvers (source module)
4. **ejs-solvers** - 13 solvers (source module) **INCLUDING QSS METHODS!**

**Total: ~48 solver implementations**
**Tested in this project: 7 solvers (15% coverage)**

**Key Question for Investigation:** Are the solvers in core-solvers and ejs-solvers identical to those in the JAR files, or are they different implementations?

---

## Quick Reference Tables

### Table 1: Solver Count by Source

| Source | Type | Location | Total Solvers | Tested | Coverage |
|--------|------|----------|---------------|--------|----------|
| **osp.jar** | JAR | `/storage/develop/opensourcephysics/00-core/` | 16 | 0 | 0% |
| **ejs_lib.jar** | JAR | `/storage/develop/opensourcephysics/01-ejs/EJS/bin/` | 13 | 6 | 46% |
| **core-solvers** | Source | `/storage/develop/opensourcephysics/05-ode/core-solvers/` | 6 | 1 | 17% |
| **ejs-solvers** | Source | `/storage/develop/opensourcephysics/05-ode/ejs-solvers/` | 13 | 0 | 0% |
| **TOTAL** | - | - | **~48** | **7** | **15%** |



### Table 2: Solver Types Across All Sources

| Solver Type | osp.jar | ejs_lib.jar | core-solvers | ejs-solvers | Total |
|-------------|---------|-------------|--------------|-------------|-------|
| **Explicit Fixed-Step** | 6 | 3 | 0 | 3 | 6 unique |
| **Adaptive RK** | 4 | 7 | 2 | 7 | 8 unique |
| **Implicit** | 0 | 3 | 3 | 1 | 3 unique |
| **Multistep** | 3 | 0 | 0 | 0 | 3 unique |
| **Symplectic** | 2 | 0 | 0 | 0 | 2 unique |
| **QSS** | 0 | 0 | 0 | 3 | 3 unique |
| **Other** | 1 | 0 | 1 | 0 | 1 unique |



### Table 3: Specific Solvers by Source

| Solver Name | osp.jar | ejs_lib.jar | core-solvers | ejs-solvers | Tested? |
|-------------|---------|-------------|--------------|-------------|---------|
| **Euler** | ✅ | ✅ | ❌ | ✅ | ✅ EJS-lib |
| **EulerRichardson** | ✅ | ✅ | ❌ | ✅ | ✅ EJS-lib |
| **Ralston2** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **Heun3** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **RK4** | ✅ | ✅ | ❌ | ✅ | ✅ EJS-lib |
| **Butcher5** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **BogackiShampine23** | ❌ | ✅ | ❌ | ✅ | ❌ |
| **CashKarp45** | ✅ | ✅ | ❌ | ✅ | ❌ |
| **Dopri5** | ✅ (as DP45) | ✅ | ✅ | ✅ | ✅ EJS-lib |
| **Dopri853** | ❌ | ✅ | ✅ | ✅ | ✅ EJS-lib |
| **Fehlberg78** | ❌ | ✅ | ❌ | ✅ | ❌ |
| **Fehlberg8** | ✅ | ✅ | ❌ | ✅ | ❌ |
| **RK45** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **RK45MultiStep** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **Radau5** | ❌ | ✅ | ✅ | ✅ | ✅ Both |
| **Radau5Light** | ❌ | ✅ | ✅ | ❌ | ❌ |
| **Radau5Adaptive** | ❌ | ✅ | ✅ | ❌ | ❌ |
| **Adams4** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **Adams5** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **Adams6** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **LeapFrog** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **Verlet** | ✅ | ❌ | ❌ | ❌ | ❌ |
| **ExplicitRKSolver** | ❌ | ❌ | ✅ | ❌ | ❌ |
| **Qss** | ❌ | ❌ | ❌ | ✅ | ❌ |
| **Qss2** | ❌ | ❌ | ❌ | ✅ | ❌ |
| **Qss3** | ❌ | ❌ | ❌ | ✅ | ❌ |

---

## Detailed Source Analysis

## Source 1: osp.jar (Compiled JAR)

**Location:** `/storage/develop/opensourcephysics/00-core/osp.jar`
**Type:** Compiled binary (JAR file)
**Package:** `org.opensourcephysics.numerics`

### Inventory (16 solvers)

#### Explicit Fixed-Step (6)
| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 1 | **Euler** | 1st | Explicit RK | ❌ |
| 2 | **EulerRichardson** | 2nd | Explicit RK | ❌ |
| 3 | **Ralston2** | 2nd | Explicit RK | ❌ |
| 4 | **Heun3** | 3rd | Explicit RK | ❌ |
| 5 | **RK4** | 4th | Explicit RK | ❌ |
| 6 | **Butcher5** | 5th | Explicit RK | ❌ |

#### Adaptive Embedded RK (4)
| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 7 | **CashKarp45** | 4/5 | Embedded RK | ❌ |
| 8 | **DormandPrince45** | 4/5 | Embedded RK | ❌ |
| 9 | **Fehlberg8** | 8th | Embedded RK | ❌ |
| 10 | **RK45** | 4/5 | Wrapper | ❌ |

#### Multistep Methods (3)
| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 11 | **Adams4** | 4th | Multistep PC | ❌ |
| 12 | **Adams5** | 5th | Multistep PC | ❌ |
| 13 | **Adams6** | 6th | Multistep PC | ❌ |

#### Symplectic Integrators (2)
| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 14 | **LeapFrog** | 3rd | Symplectic | ❌ |
| 15 | **Verlet** | 2nd | Symplectic | ❌ |

#### Other (1)
| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 16 | **RK45MultiStep** | 4/5 | Adaptive/Fixed output | ❌ |

### Characteristics
- **Focus:** Comprehensive general-purpose solver library
- **Unique to this source:** Euler, Ralston2, Heun3, Butcher5, Adams4/5/6, LeapFrog, Verlet, RK45, RK45MultiStep
- **Special features:**
  - Only source with complete Adams family (4th, 5th, 6th order)
  - Only source with symplectic integrators (LeapFrog, Verlet)
  - Wide range of fixed-step RK methods (1st through 5th order)
- **Overlaps with:** ejs_lib.jar, ejs-solvers (Euler, EulerRichardson, RK4, CashKarp45, Fehlberg8)

### Status
- ✅ All 16 solvers compiled and ready to use
- ❌ **0 solvers tested** (0% coverage)
- 🔍 High priority for testing: unique solvers (Adams family, symplectic integrators, Ralston2, Heun3)

---

## Source 2: ejs_lib.jar (Compiled JAR)

**Location:** `/storage/develop/opensourcephysics/01-ejs/EJS/bin/ejs_lib.jar`
**Type:** Compiled binary (JAR file)
**Package:** `org.opensourcephysics.numerics.ode_solvers.rk`

### Inventory (13 solvers)

| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 1 | **Euler** | 1st | Fixed-step | ✅ |
| 2 | **EulerRichardson** | 2nd | Fixed-step | ✅ |
| 3 | **RK4** | 4th | Fixed-step | ✅ |
| 4 | **BogackiShampine23** | 3(2) | Adaptive RK | ❌ |
| 5 | **CashKarp45** | 5(4) | Adaptive RK | ❌ |
| 6 | **Dopri5** | 5(4) | Adaptive RK | ✅ |
| 7 | **Dopri853** | 8(5,3) | Adaptive RK | ✅ |
| 8 | **Fehlberg78** | 7(8) | Adaptive RK | ❌ |
| 9 | **Fehlberg8** | 8th | Adaptive RK | ❌ |
| 10 | **Radau5** | 5th | Implicit | ✅ |
| 11 | **Radau5Light** | 5th | Implicit | ❌ |
| 12 | **Radau5Adaptive** | 5th | Implicit | ❌ |
| 13 | **+ variants in rk package** | - | Various | ❌ |

### Characteristics
- **Focus:** Comprehensive RK methods from low to very high order
- **Unique to this source:** Euler, RK4, BogackiShampine23, Fehlberg78, Fehlberg8
- **Special features:** Widest variety of adaptive embedded methods
- **Overlaps with:** osp.jar, core-solvers, ejs-solvers (many overlaps!)

### Status
- ✅ All 13 solvers compiled and ready to use
- ✅ **6 solvers tested** (46% coverage) - BEST COVERAGE
- 🔍 7 untested (BogackiShampine23, CashKarp45, Fehlberg78/8, Radau5Light/Adaptive)

---

## Source 3: core-solvers (Source Module)

**Location:** `/storage/develop/opensourcephysics/05-ode/core-solvers/`
**Type:** Source code (compiled to build/)
**Package:** `org.opensourcephysics.ode`

### Inventory (6 solvers)

| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 1 | **Dopri5** | 5(4) | Adaptive RK | ❌ |
| 2 | **Dopri853** | 8(5,3) | Adaptive RK | ❌ |
| 3 | **ExplicitRKSolver** | - | Base class | ❌ |
| 4 | **Radau5** | 5th | Implicit | ✅ |
| 5 | **Radau5Light** (IRK) | 5th | Implicit | ❌ |
| 6 | **Radau5Adaptive** (IRK) | 5th | Implicit | ❌ |

### Characteristics
- **Focus:** High-quality implementations of key algorithms
- **Unique to this source:** ExplicitRKSolver (base class for custom methods)
- **Special features:** IRK (Implicit Runge-Kutta) framework
- **Overlaps with:** ejs_lib.jar (Dopri5, Dopri853, Radau5 variants)

### Status
- ✅ Source available, builds to build/
- ✅ **1 solver tested** (OSP-Radau5)
- 🔍 5 untested (17% coverage)
- ❓ **Question:** Are these identical to ejs_lib.jar versions or different implementations?

---

## Source 4: ejs-solvers (Source Module) **NEW!**

**Location:** `/storage/develop/opensourcephysics/05-ode/ejs-solvers/`
**Type:** Source code (uncompiled?)
**Packages:**
- `org.opensourcephysics.numerics.rk`
- `org.opensourcephysics.numerics.qss` **(QSS METHODS!)**

### Inventory (13+ solvers)

#### Traditional RK Methods (10)

| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 1 | **Euler** | 1st | Fixed-step | ❌ |
| 2 | **EulerRichardson** | 2nd | Fixed-step | ❌ |
| 3 | **RK4** | 4th | Fixed-step | ❌ |
| 4 | **BogackiShampine23** | 3(2) | Adaptive RK | ❌ |
| 5 | **CashKarp45** | 5(4) | Adaptive RK | ❌ |
| 6 | **Dopri5** | 5(4) | Adaptive RK | ❌ |
| 7 | **Dopri853** | 8(5,3) | Adaptive RK | ❌ |
| 8 | **Fehlberg78** | 7(8) | Adaptive RK | ❌ |
| 9 | **Fehlberg8** | 8th | Adaptive RK | ❌ |
| 10 | **Radau5** | 5th | Implicit | ❌ |

#### QSS Methods (3) **UNIQUE!**

| # | Solver | Order | Type | Tested |
|---|--------|-------|------|--------|
| 11 | **Qss** | 1st | Quantized State | ❌ |
| 12 | **Qss2** | 2nd | Quantized State | ❌ |
| 13 | **Qss3** | 3rd | Quantized State | ❌ |

### Characteristics
- **Focus:** EJS solver implementations + QSS methods
- **Unique to this source:** QSS, Qss2, Qss3 (completely different paradigm!)
- **Special features:**
  - Multirate ODE framework
  - QSS (Quantized State Systems) - discrete-event simulation approach
  - Good for stiff systems and systems with widely varying time scales
- **Overlaps with:** ejs_lib.jar (RK methods appear identical in name)

### Status
- ✅ Source available
- ❓ Build status unknown
- ❌ **0 solvers tested** (0% coverage)
- ❓ **Critical Question:** Are these RK methods identical to ejs_lib.jar or different implementations?

### QSS Methods - Special Note

**QSS (Quantized State Systems)** represent a fundamentally different approach:
- **Traditional ODE solvers:** Time-stepping (advance solution at regular or adaptive time steps)
- **QSS methods:** Discrete-event simulation (advance solution when state changes by quantum)

**Applications:**
- Stiff systems
- Systems with discontinuities
- Hybrid continuous/discrete systems
- Systems with widely varying time scales

**Literature:**
- Kofman & Junco (2001): "Quantized-state systems"
- Cellier & Kofman (2006): "Continuous System Simulation"

---

## Critical Investigation Needed

### Question 1: core-solvers vs JAR files

**Are the solvers in core-solvers identical to those in JAR files?**

Potentially same implementations:
- **core-solvers Dopri5** vs **ejs_lib.jar Dopri5** vs **osp.jar DormandPrince45**
- **core-solvers Dopri853** vs **ejs_lib.jar Dopri853**
- **core-solvers Radau5** vs **ejs_lib.jar Radau5**

**Our test results already show:** OSP-Radau5 (core-solvers) performs VERY differently than EJS-Radau5 (ejs_lib.jar):
- OSP-Radau5: 16 steps, error 5.56×10⁻⁷
- EJS-Radau5: 51 steps, error 1.10×10⁻⁵

**This suggests:** Different implementations or different parameter tuning!

### Question 2: ejs-solvers vs ejs_lib.jar

**Are the solvers in ejs-solvers source code identical to compiled ejs_lib.jar?**

Possibilities:
1. **Identical:** ejs-solvers is the source for ejs_lib.jar
2. **Different versions:** ejs-solvers is newer/older than ejs_lib.jar
3. **Different implementations:** Separate implementations with same names

**How to investigate:**
- Compare source code in ejs-solvers with decompiled ejs_lib.jar
- Compare package names and structure
- Test identical problems and compare results
- Check version numbers and dates

---

## Overlap Analysis

### Solvers Present in Multiple Sources

#### EulerRichardson (3 sources)
1. osp.jar: `org.opensourcephysics.numerics.EulerRichardson`
2. ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.EulerRichardson`
3. ejs-solvers: `org.opensourcephysics.numerics.rk.EulerRichardson`

#### CashKarp45 (3 sources)
1. osp.jar: `org.opensourcephysics.numerics.CashKarp45`
2. ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.CashKarp45`
3. ejs-solvers: `org.opensourcephysics.numerics.rk.CashKarp45`

#### Dopri5 / DormandPrince45 (4 sources!)
1. osp.jar: `org.opensourcephysics.numerics.DormandPrince45`
2. ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.Dopri5`
3. core-solvers: `org.opensourcephysics.ode.Dopri5`
4. ejs-solvers: `org.opensourcephysics.numerics.rk.Dopri5`

#### Dopri853 (3 sources)
1. ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.Dopri853`
2. core-solvers: `org.opensourcephysics.ode.Dopri853`
3. ejs-solvers: `org.opensourcephysics.numerics.rk.Dopri853`

#### Radau5 (3 sources)
1. ejs_lib.jar: `org.opensourcephysics.numerics.ode_solvers.rk.Radau5`
2. core-solvers: `org.opensourcephysics.ode.Radau5`
3. ejs-solvers: `org.opensourcephysics.numerics.rk.Radau5`

---

## Testing Coverage Summary

### What Was Tested (7 solvers)

**From ejs_lib.jar:**
1. EJS-Euler ✅
2. EJS-EulerRichardson ✅
3. EJS-RK4 ✅
4. EJS-Dopri5 ✅
5. EJS-Dopri853 ✅
6. EJS-Radau5 ✅

**From core-solvers:**
7. OSP-Radau5 ✅

**From osp.jar:** None ❌
**From ejs-solvers:** None ❌

### Overall Coverage

| Source | Tested | Total | Coverage |
|--------|--------|-------|----------|
| osp.jar | 0 | 16 | 0% |
| ejs_lib.jar | 6 | 13 | 46% |
| core-solvers | 1 | 6 | 17% |
| ejs-solvers | 0 | 13 | 0% |
| **TOTAL** | **7** | **~48** | **15%** |

---

## Recommendations for Future Testing

### Priority 1: Unique Solvers (Not Available Elsewhere)

**From osp.jar:**
1. ✨ **Adams5** - Only multistep method available
2. ✨ **Butcher5** - Unique 5th order RK
3. ✨ **LeapFrog** - Symplectic (Hamiltonian systems)
4. ✨ **Verlet** - Symplectic (molecular dynamics)

**From ejs-solvers:**
5. ✨ **Qss** - QSS 1st order (discrete-event simulation)
6. ✨ **Qss2** - QSS 2nd order
7. ✨ **Qss3** - QSS 3rd order

### Priority 2: Cross-Implementation Comparison

**Test same solver from multiple sources:**
8. **Dopri5:** Test all 4 versions (osp.jar/DP45, ejs_lib, core-solvers, ejs-solvers)
9. **Dopri853:** Test all 3 versions (ejs_lib, core-solvers, ejs-solvers)
10. **Radau5:** Expand test (already tested 2, add ejs-solvers version)
11. **EulerRichardson:** Test all 3 versions
12. **CashKarp45:** Test all 3 versions

### Priority 3: Untested High-Performance Methods

**From ejs_lib.jar:**
13. **BogackiShampine23** - 3rd order adaptive
14. **Fehlberg78** - Very high order (7/8)
15. **Fehlberg8** - Ultra high order
16. **Radau5Light** - Lightweight implicit
17. **Radau5Adaptive** - Enhanced implicit

---

## Summary Statistics

### Solver Counts
- **Total implementations:** ~48
- **Unique algorithms:** ~28
- **Tested:** 7 (15%)
- **Untested:** 41 (85%)

### By Solver Type
- **Explicit fixed-step:** 6 unique (Euler, EulerRichardson, Ralston2, Heun3, RK4, Butcher5)
- **Adaptive RK:** 8 unique
- **Implicit:** 3 unique (Radau5, Radau5Light, Radau5Adaptive)
- **Multistep:** 3 unique (Adams4, Adams5, Adams6)
- **Symplectic:** 2 unique (LeapFrog, Verlet)
- **QSS:** 3 unique (Qss, Qss2, Qss3)
- **Other:** RK45, RK45MultiStep, ExplicitRKSolver

### Sources
- **JAR files (compiled):** 2 sources, 29 solvers (16 + 13)
- **Source modules:** 2 sources, 19 solvers (6 + 13)
- **Overlap:** Significant (many solvers appear in 2-4 sources)

### Key Unknowns
❓ Are core-solvers implementations same as JAR versions?
❓ Are ejs-solvers implementations same as ejs_lib.jar?
❓ What are the version/date relationships?
❓ Are there performance differences beyond step control?

---

## Next Steps

1. **Investigate source relationships** (is ejs-solvers the source for ejs_lib.jar?)
2. **Test unique solvers** (Adams5, Butcher5, LeapFrog, Verlet, QSS methods)
3. **Cross-implementation comparison** (test same solver from different sources)
4. **Build status** (ensure ejs-solvers can be compiled)
5. **Version analysis** (check dates, version numbers, changelogs)

---

*Document updated: 2024-12-06*
*Now includes ALL FOUR sources of ODE solvers*
*CORRECTED: osp.jar has 16 solvers (not 7)*
*Total: ~48 solver implementations, 15% tested*
