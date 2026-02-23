# Heap / Priority Queue Problems

## Core Patterns

### 1. Top K Pattern
- **Min-heap of size K**: maintain K largest elements. Top = Kth largest. O(n log k).
- **Max-heap of size K**: maintain K smallest elements. Top = Kth smallest.
- Alternative: **Bucket sort** for O(n) when range is bounded (e.g., Top K Frequent).

### 2. Two-Heap Pattern (Running Median)
- Max-heap for the lower half, min-heap for the upper half.
- Keep balanced: sizes differ by at most 1.
- Median = top of max-heap (odd), or average of both tops (even).

### 3. Merge K Sorted Pattern
- Min-heap holding one element from each of K lists.
- Poll minimum, advance that list's pointer, push next element.
- Used in: Merge K Sorted Lists, Smallest Range, Design Twitter.

### 4. Greedy + Heap
- Task Scheduler: always schedule most frequent task first.
- IPO: sort by requirement, greedily pick most profitable affordable project.

## When to Use Heap vs Sorting
- Need top K from stream → Heap (O(n log k) vs O(n log n))
- Need top K once, memory matters → QuickSelect (O(n) average)
- Need all sorted → Just sort

## Common Mistakes
- Confusing min-heap vs max-heap direction in Java PriorityQueue (default is min)
- Not handling empty heap before peek/poll
- Lazy deletion: must validate popped elements are still valid
