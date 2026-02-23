# Design / Implementation Problems

## Core Patterns

### 1. HashMap + Doubly Linked List (LRU Cache)
The classic O(1) eviction cache:
- HashMap: key → node for O(1) lookup.
- Doubly linked list: maintains access/insertion order.
- Sentinel head/tail nodes eliminate null checks.

**Operations:**
- get: look up in map, move node to head, return value.
- put: add/update node at head, evict tail if over capacity.

### 2. Frequency Bucket List (LFU, All O`one)
For frequency-based operations:
- Track count per key.
- Group keys by count using buckets (LinkedHashSet for LRU within same frequency).
- Track minFreq globally for O(1) eviction.

### 3. ArrayList + HashMap (RandomizedSet)
For O(1) insert, delete, and getRandom:
- ArrayList for O(1) index-based access (random).
- HashMap: value → index.
- Delete: swap with last element, remove last.

### 4. Token Bucket Rate Limiter
Per-client rate limiting:
- Each client has tokens (burst capacity).
- Refill based on elapsed time since last request.
- Consume 1 token per request; reject if empty.

### 5. Merge K Sorted (Twitter Feed)
Design Twitter's getNewsFeed uses the same pattern as Merge K Sorted Lists:
- Each user's tweets form a sorted list (by timestamp).
- Max-heap merges tweets from user + followees.

## Common Interview Tips
- Always clarify: thread safety needed? distributed or single machine?
- Start with interface design, then data structures, then implement.
- Handle edge cases: empty state, capacity 0, self-follow, etc.
