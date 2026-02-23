# Sliding Window Problems

## Core Patterns

### 1. Fixed-Size Window
Window size is known upfront (e.g., Find All Anagrams — window = pattern length).
- Maintain frequency array/map of window.
- Slide: add right element, remove left element, check condition.

### 2. Variable-Size Window
Window expands right, shrinks left when invalid.
```
Template:
  left = 0
  for right in range(n):
      add nums[right] to window
      while window is invalid:
          remove nums[left] from window
          left++
      update answer with (right - left + 1)
```

### 3. AtMost(K) - AtMost(K-1) = Exactly(K)
Counting subarrays with **exactly K** of something is hard. Instead:
- `atMost(K)` counts subarrays with at most K (easy with sliding window).
- `exactly(K) = atMost(K) - atMost(K-1)`.

Used in: Subarrays with K Distinct, Count Substrings K Distinct, Binary Subarrays With Sum.

### 4. Monotonic Deque for Window Maximum/Minimum
- Maintain a deque of indices in decreasing order of values.
- Front = current window maximum.
- New elements pop all smaller elements from back.

## Complexity Summary
All solutions are **O(n)** — each element enters and leaves the window at most once.

## Common Mistakes
- Off-by-one errors on window boundaries
- Not handling the "shrink" phase correctly (while vs if)
- Forgetting to update answer **after** the while loop, not inside it
