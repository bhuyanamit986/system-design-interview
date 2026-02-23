# Binary Search on Answer Problems

## Core Patterns

### 1. Binary Search on Answer (Minimize Maximum / Maximize Minimum)
**Template:**
```java
int lo = minPossible, hi = maxPossible;
while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    if (feasible(mid)) {
        hi = mid;       // try smaller
    } else {
        lo = mid + 1;   // need larger
    }
}
return lo; // minimum feasible answer
```

For "maximize minimum":
```java
while (lo < hi) {
    int mid = lo + (hi - lo + 1) / 2;  // upper mid to avoid infinite loop
    if (feasible(mid)) {
        lo = mid;       // try larger
    } else {
        hi = mid - 1;   // need smaller
    }
}
```

### 2. Search Space Reasoning
| Problem | Search Space | Feasibility Check |
|---------|-------------|-------------------|
| Ship Packages | [max(w), sum(w)] | Can ship in D days? |
| Koko Bananas | [1, max(piles)] | Can eat in H hours? |
| Split Array | [max(arr), sum(arr)] | Can split into ≤ K parts? |
| Aggressive Cows | [1, max_pos - min_pos] | Can place C cows? |

### 3. Modified Binary Search on Sorted Arrays
- **Rotated sorted array**: identify which half is sorted, narrow accordingly.
- **Peak element**: follow ascending slope.
- **Single element**: check pair alignment pattern.

## Key Insight
If you can write a function `feasible(x)` that returns true for all x ≥ answer (or ≤ answer), you can binary search on x.

## Common Mistakes
- Integer overflow in `lo + hi`: use `lo + (hi - lo) / 2`
- Infinite loop with `lo = mid`: use upper-mid `lo + (hi - lo + 1) / 2`
- Wrong search space bounds
