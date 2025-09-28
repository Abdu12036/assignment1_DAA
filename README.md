# Divide and Conquer Algorithms. Assignment 1

## ✅ Algorithms Implemented
- **MergeSort**
    - Insertion sort cutoff (`n <= 16`)
    - Reusable buffer to minimize allocations
- **QuickSort**
    - Randomized pivot
    - Tail recursion optimization (always recurse on smaller partition)
- **Deterministic Select (Median-of-Medians)**
    - Guaranteed linear-time selection
    - Group-of-5 pivot strategy
- **Closest Pair of Points (2D)**
    - Divide-and-conquer with strip scanning

**Metrics collected:**
- Runtime (ns)
- Recursion depth
- Number of comparisons
- Number of allocations

---

## 🏗 Architecture Notes

### Recursion depth control
- QuickSort always recurses on the **smaller partition** → depth ≤ `O(log n)`
- Deterministic Select recurses only into the **side containing the k-th element**, and prefers the smaller side

### Memory allocations
- MergeSort reuses a **single buffer** to avoid repeated allocations
- Closest Pair reuses arrays for strip checking

### Cutoffs
- MergeSort switches to **Insertion Sort** for small subarrays → improves **cache efficiency**

---

## 📊 Recurrence Analyses

### MergeSort
- Recurrence:  
  `T(n) = 2T(n/2) + Θ(n)`
- Master Theorem Case 2:  
  `f(n) = Θ(n) = Θ(n^log₂2)`
- Result:  
  **Θ(n log n)**

### QuickSort (expected case)
- Recurrence:  
  `T(n) = T(αn) + T((1−α)n) + Θ(n)`  
  (α chosen randomly)
- Expected depth: `O(log n)`
- Runtime:  
  **Average Θ(n log n)**  
  **Worst-case Θ(n²)**

### Deterministic Select (Median-of-Medians)
- Recurrence:  
  `T(n) = T(n/5) + T(7n/10) + Θ(n)`
- Akra–Bazzi intuition → dominated by linear term
- Result:  
  **Θ(n)**

### Closest Pair of Points (2D)
- Recurrence:  
  `T(n) = 2T(n/2) + Θ(n)`
- Same as MergeSort
- Result:  
  **Θ(n log n)**

---

## 📈 Experimental Results

### How experiments were run
- CLI program generated CSV results for each algorithm
- Metrics measured:
    - Runtime
    - Recursion depth
    - Comparisons vs input size

### Discussion of constants
- Insertion sort cutoff → speeds up MergeSort for small `n` (cache locality)
- Randomized QuickSort → fast in practice, though duplicates may slow it down
- Median-of-Medians Select → Θ(n) guaranteed but **higher constants** (slower than sorting for small `n`)
- Closest Pair → follows `n log n` scaling, but **strip-check overhead** is noticeable on small inputs

---

## 📝 Summary
- **MergeSort, QuickSort, Closest Pair** → experimental results matched theoretical Θ(n log n) scaling
- **Deterministic Select** → linear scaling confirmed, but slower for small inputs compared to sorting
- **Constant factors** (cache, memory allocation, JVM GC) influenced performance
- **Recursion depth** bounded as expected (`QuickSort ≤ ~2 log₂n`)

---
