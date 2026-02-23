# BFS / Graph Propagation Problems

## Core Patterns

### 1. Multi-source BFS
When spread starts from **multiple sources simultaneously** (rotten oranges, fire spread, delayed flights):
- Add ALL sources to the queue initially.
- BFS level-by-level (each level = one time unit).

### 2. Topological Sort (Kahn's Algorithm)
For dependency ordering (course prerequisites):
1. Build adjacency list and in-degree array.
2. Start from nodes with in-degree 0.
3. Process each node, decrement neighbors' in-degrees.
4. If all nodes processed → no cycle.

### 3. Dijkstra's Algorithm
For shortest path in weighted graphs:
- Use priority queue (min-heap) ordered by distance.
- Always process the closest unvisited node.
- Skip nodes already processed with shorter distance.

### 4. Graph Cloning
BFS/DFS with a HashMap mapping original → clone nodes.

### 5. Leaf Removal (Tree Centroid)
For Minimum Height Trees, repeatedly peel leaves until 1-2 nodes remain.

## Complexity Summary
All algorithms: **O(V + E)** time, O(V + E) space.
Dijkstra: **O(E log V)** with binary heap.

## Common Mistakes
- Forgetting to mark nodes as visited **before** adding to queue (causes duplicates)
- Not handling disconnected components
- Using DFS where BFS guarantees shortest path
