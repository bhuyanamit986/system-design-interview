# Cashfree DSA Interview Preparation — Java Solutions

Comprehensive collection of **70 DSA problems** organized by topic, targeting patterns frequently asked at **Cashfree** and similar fintech companies. Every solution includes the approach, time/space complexity, and runnable test cases.

---

## Directory Structure

```
DSA_Problems/
├── 01_Hashing_and_Pairs/       # 10 problems — Remainder trick, prefix sum + hashmap
├── 02_Sliding_Window/           # 10 problems — Fixed/variable window, atMost K trick
├── 03_BFS_Graph/                # 9 problems  — Multi-source BFS, topological sort, Dijkstra
├── 04_Heap_PriorityQueue/       # 10 problems — Min/max heap, two heaps, merge K sorted
├── 05_Binary_Search/            # 10 problems — Binary search on answer, rotated arrays
├── 06_String_Parsing/           # 11 problems — atoi, Roman conversion, calculators
└── 07_Design_Problems/          # 10 problems — LRU/LFU cache, rate limiter, random set
```

---

## 1. Hashing + Pair / Modulo Based Problems

**Core Technique:** Remainder frequency trick, prefix sum + HashMap, reducing O(n^2) to O(n).

| # | Problem | File | Key Idea |
|---|---------|------|----------|
| 1 | Pairs of Songs Divisible by 60 | `PairsOfSongsDivisibleBy60.java` | Remainder array of size 60, complement = (60-r)%60 |
| 2 | Subarray Sum Equals K | `SubarraySumEqualsK.java` | Prefix sum + HashMap counting (prefixSum - k) |
| 3 | Count Number of Nice Subarrays | `CountNiceSubarrays.java` | Convert odd=1, even=0, then prefix sum = k |
| 4 | Continuous Subarray Sum (multiple of K) | `ContinuousSubarraySum.java` | Prefix sum modulo K + first-occurrence index map |
| 5 | Longest Subarray with Equal 0s and 1s | `LongestSubarrayEqual0sAnd1s.java` | Replace 0→-1, find longest subarray with sum=0 |
| 6 | Count Pairs with Given XOR | `CountPairsWithGivenXOR.java` | For each a, complement b = a XOR k |
| 7 | Longest Consecutive Sequence | `LongestConsecutiveSequence.java` | HashSet, only start chains from sequence start |
| 8 | Check Array Pairs Divisible by K | `CheckArrayPairsDivisibleByK.java` | Remainder frequency matching, handle negatives |
| 9 | Find All Anagrams in a String | `FindAllAnagrams.java` | Fixed-size sliding window + 26-char frequency match |
| 10 | Maximum Size Subarray Sum Equals k | `MaxSizeSubarraySumEqualsK.java` | Prefix sum + first-occurrence map for max length |

**Pattern Recognition:**
- "Subarray with sum = X" → Prefix Sum + HashMap
- "Pairs with property mod K" → Remainder frequency array
- "Longest subarray with condition" → Prefix sum + first-occurrence HashMap

---

## 2. Sliding Window

**Core Technique:** Fixed window, variable window, atMost(K) - atMost(K-1) = exactly(K), frequency map.

| # | Problem | File | Key Idea |
|---|---------|------|----------|
| 1 | Longest Substring Without Repeating | `LongestSubstringWithoutRepeating.java` | Variable window + last-seen index HashMap |
| 2 | Maximum Erasure Value | `MaximumErasureValue.java` | Variable window + HashSet for uniqueness |
| 3 | Minimum Window Substring | `MinimumWindowSubstring.java` | Expand to satisfy, shrink to minimize |
| 4 | Longest Repeating Character Replacement | `LongestRepeatingCharacterReplacement.java` | Window valid when (size - maxFreq) <= k |
| 5 | Subarrays with K Distinct Integers | `SubarraysWithKDistinct.java` | exactly(K) = atMost(K) - atMost(K-1) |
| 6 | Count Substrings K Distinct Chars | `CountSubstringsKDistinct.java` | Same atMost trick applied to strings |
| 7 | Sliding Window Maximum | `SlidingWindowMaximum.java` | Monotonic decreasing deque |
| 8 | Fruit Into Baskets | `FruitIntoBaskets.java` | Longest subarray with at most 2 distinct |
| 9 | Longest Subarray of 1s After Deleting | `LongestSubarrayOf1sAfterDeleting.java` | Window allowing at most 1 zero |
| 10 | Binary Subarrays With Sum | `BinarySubarraysWithSum.java` | Prefix sum or atMost(goal) - atMost(goal-1) |

**Pattern Recognition:**
- "Longest/shortest subarray with condition" → Variable sliding window
- "Exactly K" → atMost(K) - atMost(K-1) decomposition
- "Maximum in window" → Monotonic deque

---

## 3. BFS / Graph Propagation

**Core Technique:** Multi-source BFS, topological sort (Kahn's), Dijkstra, cycle detection.

| # | Problem | File | Key Idea |
|---|---------|------|----------|
| 1 | Number of Islands | `NumberOfIslands.java` | BFS flood fill, mark visited |
| 2 | Rotten Oranges | `RottenOranges.java` | Multi-source BFS, level = 1 minute |
| 3 | Course Schedule | `CourseSchedule.java` | Topological sort, check for cycle |
| 4 | Course Schedule II | `CourseScheduleII.java` | Topological sort, return ordering |
| 5 | Clone Graph | `CloneGraph.java` | BFS + HashMap (old→new node mapping) |
| 6 | Word Ladder | `WordLadder.java` | BFS, try all 26 chars at each position |
| 7 | Minimum Height Trees | `MinimumHeightTrees.java` | Leaf removal (topological peeling) to find centroid |
| 8 | Network Delay Time | `NetworkDelayTime.java` | Dijkstra's algorithm with min-heap |
| 9 | Find Eventual Safe States | `FindEventualSafeStates.java` | Reverse graph + topological sort from terminals |
| 10 | Shortest Path in Binary Matrix | `ShortestPathBinaryMatrix.java` | 8-directional BFS |

**Pattern Recognition:**
- "Spread/propagation" → Multi-source BFS
- "Dependencies/prerequisites" → Topological Sort
- "Shortest path (unweighted)" → BFS
- "Shortest path (weighted)" → Dijkstra

---

## 4. Heap / Priority Queue

**Core Technique:** Min/max heap, two-heap pattern, merge K sorted, custom comparator.

| # | Problem | File | Key Idea |
|---|---------|------|----------|
| 1 | Top K Frequent Elements | `TopKFrequentElements.java` | Min-heap of size K (+ bucket sort alternative) |
| 2 | K Closest Points to Origin | `KClosestPoints.java` | Max-heap of size K |
| 3 | Merge K Sorted Lists | `MergeKSortedLists.java` | Min-heap holding heads of K lists |
| 4 | Find Median from Data Stream | `FindMedianFromDataStream.java` | Two heaps: maxHeap (lower) + minHeap (upper) |
| 5 | Kth Largest Element | `KthLargestElement.java` | Min-heap of size K (+ QuickSelect) |
| 6 | Task Scheduler | `TaskScheduler.java` | Max-heap + cooldown queue (+ formula approach) |
| 7 | Reorganize String | `ReorganizeString.java` | Greedy: always place most frequent char |
| 8 | Sliding Window Maximum (Heap) | `SlidingWindowMaximumHeap.java` | Max-heap with lazy deletion |
| 9 | Smallest Range Covering K Lists | `SmallestRangeCoveringKLists.java` | Min-heap tracking pointers across K lists |
| 10 | IPO (Maximize Capital) | `IPO.java` | Sort by capital + max-heap on profit |

**Pattern Recognition:**
- "Top K / Kth largest" → Heap of size K
- "Running median" → Two heaps (max + min)
- "Merge K sorted" → Min-heap with K pointers
- "Greedy scheduling" → Max-heap + cooldown

---

## 5. Binary Search on Answer

**Core Technique:** Search space reasoning, monotonic property detection, feasibility check.

| # | Problem | File | Key Idea |
|---|---------|------|----------|
| 1 | Capacity To Ship Packages | `CapacityToShipPackages.java` | BS on capacity [max, sum], greedy feasibility |
| 2 | Koko Eating Bananas | `KokoEatingBananas.java` | BS on speed [1, max], check hours |
| 3 | Split Array Largest Sum | `SplitArrayLargestSum.java` | BS on max subarray sum, greedy split |
| 4 | Min Days to Make Bouquets | `MinDaysToMakeBouquets.java` | BS on days, count consecutive bloomed |
| 5 | Aggressive Cows | `AggressiveCows.java` | BS on min distance, greedy placement |
| 6 | Find Peak Element | `FindPeakElement.java` | BS on slope direction |
| 7 | Search in Rotated Sorted Array | `SearchInRotatedSortedArray.java` | Identify sorted half, narrow search |
| 8 | Median of Two Sorted Arrays | `MedianOfTwoSortedArrays.java` | BS on partition of smaller array |
| 9 | Single Element in Sorted Array | `SingleElementInSortedArray.java` | BS on pair index pattern shift |
| 10 | Find Min in Rotated Sorted Array | `FindMinInRotatedSortedArray.java` | Compare mid vs right endpoint |

**Pattern Recognition:**
- "Minimize the maximum" or "Maximize the minimum" → Binary Search on Answer
- "Rotated sorted array" → Modified binary search (identify sorted half)
- "Feasibility function is monotonic" → Binary search on answer

---

## 6. String Parsing / Implementation

**Core Technique:** Clean parsing, edge cases, overflow handling, stack-based evaluation.

| # | Problem | File | Key Idea |
|---|---------|------|----------|
| 1 | String to Integer (atoi) | `StringToInteger.java` | Sequential parse: spaces → sign → digits → overflow |
| 2 | Integer to Roman | `IntegerToRoman.java` | Greedy with value table (include subtractive forms) |
| 3 | Roman to Integer | `RomanToInteger.java` | Right-to-left scan, subtract if curr < prev |
| 4 | Decode String | `DecodeString.java` | Two stacks: counts + strings |
| 5 | Basic Calculator I | `BasicCalculator.java` | Stack for sign management with parentheses |
| 6 | Basic Calculator II | `BasicCalculatorII.java` | Stack with deferred evaluation (* / immediate) |
| 7 | Valid Number | `ValidNumber.java` | State-tracking flags: seenDigit, seenDot, seenE |
| 8 | Multiply Strings | `MultiplyStrings.java` | Grade-school multiplication with result array |
| 9 | Compare Version Numbers | `CompareVersionNumbers.java` | Two-pointer segment-by-segment parsing |
| 10 | Add Strings | `AddStrings.java` | Right-to-left elementary addition with carry |
| 11 | Expression Add Operators | `ExpressionAddOperators.java` | Backtracking with prev-operand for * precedence |

**Pattern Recognition:**
- "Parse expression with precedence" → Stack-based evaluation
- "Nested brackets" → Stack (push on open, process on close)
- "Large number arithmetic" → String-based digit-by-digit computation

---

## 7. Design / Implementation Problems

**Core Technique:** HashMap + Doubly Linked List, clean class design, edge handling.

| # | Problem | File | Key Idea |
|---|---------|------|----------|
| 1 | LRU Cache | `LRUCache.java` | HashMap + doubly linked list with sentinel nodes |
| 2 | LFU Cache | `LFUCache.java` | Three HashMaps + LinkedHashSet per frequency |
| 3 | Design Hit Counter | `DesignHitCounter.java` | Queue or circular array of size 300 |
| 4 | Design Circular Queue | `DesignCircularQueue.java` | Array with front/rear pointers, modular arithmetic |
| 5 | Insert Delete GetRandom O(1) | `InsertDeleteGetRandomO1.java` | ArrayList + HashMap, swap-with-last for O(1) delete |
| 6 | Time Based Key-Value Store | `TimeBasedKeyValueStore.java` | HashMap + TreeMap with floorKey() |
| 7 | Rate Limiter (Token Bucket) | `RateLimiter.java` | Per-client bucket: refill based on elapsed time |
| 8 | Design Twitter | `DesignTwitter.java` | Merge K sorted lists pattern for news feed |
| 9 | Design Parking System | `DesignParkingSystem.java` | Simple counter array |
| 10 | All O`one Data Structure | `AllOoneDataStructure.java` | DLL of count-buckets + HashMap for O(1) min/max |

**Pattern Recognition:**
- "O(1) eviction with ordering" → HashMap + Doubly Linked List
- "O(1) insert/delete/random" → ArrayList + HashMap (swap trick)
- "Frequency-based" → Bucket lists organized by frequency

---

## How to Run

Each file is a standalone Java program with a `main` method:

```bash
cd DSA_Problems/01_Hashing_and_Pairs
javac SubarraySumEqualsK.java
java SubarraySumEqualsK
```

---

## Study Plan

| Week | Focus | Hours/Day |
|------|-------|-----------|
| 1 | Hashing + Sliding Window | 2-3 hrs |
| 2 | BFS/Graph + Heap | 2-3 hrs |
| 3 | Binary Search + String Parsing | 2-3 hrs |
| 4 | Design Problems + Review | 2-3 hrs |

**Tips for Cashfree interviews:**
- They heavily favor **hashing/modulo** problems (e.g., "sum divisible by 120")
- **BFS propagation** problems like "Affected Delayed Flights" are common
- **Implementation** problems (Roman conversion, atoi) test clean coding
- **Design** questions (LRU Cache, Rate Limiter) appear at SDE2 level
