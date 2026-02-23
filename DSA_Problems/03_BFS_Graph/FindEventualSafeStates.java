import java.util.*;

/**
 * LeetCode 802: Find Eventual Safe States
 *
 * APPROACH: Reverse Graph + Topological Sort
 * - A node is safe if every path from it leads to a terminal node (no outgoing edges).
 * - Reverse the graph: terminal nodes become sources (in-degree 0 in reversed graph).
 * - BFS from terminal nodes. Nodes reached are "safe".
 *
 * Alternative: DFS with 3-state coloring (WHITE/GRAY/BLACK) to detect cycles.
 *
 * Time: O(V + E)   Space: O(V + E)
 */
public class FindEventualSafeStates {

    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<List<Integer>> reverseAdj = new ArrayList<>();
        int[] outDegree = new int[n];

        for (int i = 0; i < n; i++) reverseAdj.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int next : graph[i]) {
                reverseAdj.get(next).add(i);
            }
            outDegree[i] = graph[i].length;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (outDegree[i] == 0) queue.offer(i);
        }

        boolean[] safe = new boolean[n];
        while (!queue.isEmpty()) {
            int node = queue.poll();
            safe[node] = true;
            for (int prev : reverseAdj.get(node)) {
                if (--outDegree[prev] == 0) queue.offer(prev);
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (safe[i]) result.add(i);
        }

        return result;
    }

    public static void main(String[] args) {
        FindEventualSafeStates sol = new FindEventualSafeStates();
        System.out.println(sol.eventualSafeNodes(new int[][]{
            {1,2},{2,3},{5},{0},{5},{},{}})); // [2, 4, 5, 6]
    }
}
