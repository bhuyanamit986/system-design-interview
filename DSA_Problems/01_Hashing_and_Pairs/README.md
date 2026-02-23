# Hashing + Pair / Modulo Based Problems

## Core Patterns

### 1. Remainder Frequency Trick
When looking for pairs where `(a + b) % k == 0`, compute `remainder = a % k` and look for complement `(k - remainder) % k` in a frequency map.

```
For sum divisible by 60:
  remainder of 20 needs complement (60 - 20) % 60 = 40
  remainder of 0  needs complement (60 - 0) % 60  = 0
```

### 2. Prefix Sum + HashMap
Transform "subarray sum equals X" into a prefix sum lookup:
- `prefixSum[j] - prefixSum[i] = X` means subarray `(i, j]` has sum X
- Store prefix sum frequencies in HashMap
- For each new prefix sum, check if `(currentSum - target)` exists

### 3. Transform and Reduce
- Equal 0s and 1s → replace 0 with -1, find longest subarray with sum 0
- Count odd numbers → replace odd=1, even=0, use prefix sum
- XOR pairs → `a XOR b = k` means `b = a XOR k`

## Complexity Summary
All solutions achieve **O(n) time** by trading space for time using HashMaps/HashSets, reducing brute-force O(n^2) approaches.

## Common Mistakes
- Forgetting to handle **negative remainders**: use `((num % k) + k) % k`
- Not initializing prefix sum map with `{0: -1}` or `{0: 1}`
- Continuous Subarray Sum: must check subarray length >= 2
