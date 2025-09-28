Algorithms Implemented

MergeSort with insertion sort cutoff and reusable buffer

QuickSort with randomized pivot and tail recursion optimization (smaller-first recursion)

Deterministic Select (Median-of-Medians) for guaranteed linear-time selection

Closest Pair of Points (2D) using divide-and-conquer and strip scanning

Metrics collected: runtime (ns), recursion depth, number of comparisons, number of allocations.

Architecture Notes

Recursion depth control:

QuickSort always recurses on the smaller partition, so depth ≤ O(log n).

Deterministic Select recurses only into the side containing the k-th element (and prefers the smaller side).

Memory allocations:

MergeSort uses a single reusable buffer, reducing repeated allocations.

Closest Pair reuses arrays for strip checking.

Cutoffs:

MergeSort switches to Insertion Sort for small subarrays, improving cache efficiency.

Recurrence Analyses

MergeSort

Recurrence: T(n) = 2T(n/2) + Θ(n)

Master Theorem Case 2: f(n) = Θ(n) = Θ(n^log₂2)

⇒ T(n) = Θ(n log n)

QuickSort (expected)

Recurrence: T(n) = T(αn) + T((1−α)n) + Θ(n), where α is random

Expected height O(log n), so average runtime Θ(n log n), worst case Θ(n²)

Deterministic Select (Median-of-Medians)

Recurrence: T(n) = T(n/5) + T(7n/10) + Θ(n)

Akra–Bazzi intuition → dominated by linear term

⇒ T(n) = Θ(n)

Closest Pair of Points (2D)

Recurrence: T(n) = 2T(n/2) + Θ(n)

Same as MergeSort

⇒ T(n) = Θ(n log n)

Experimental Results

How experiments were run

CLI program generated CSV results for each algorithm.

Measured runtime, recursion depth, comparisons vs input size.

Discussion of constants

Insertion sort cutoff speeds up MergeSort for small n due to cache locality.

Randomized QuickSort is fast in practice, though duplicates can slow it down.

Median-of-Medians (Select) guarantees Θ(n) but has higher constants → slower than sorting for small n.

Closest Pair shows n log n scaling but strip-check overhead is visible for small n.

Summary

Theory matched experiments for MergeSort, QuickSort, and Closest Pair (n log n scaling observed).

Deterministic Select: linear scaling confirmed, but slower than sorting for small inputs.

Constant factors (cache, memory allocation, JVM GC) affected performance in practice.

Recursion depth bounded as expected (QuickSort ≤ ~2 log₂n).