import java.util.*;

/**
 * LeetCode 310: Minimum Height Trees
 *
 * APPROACH: Topological Peeling (Leaf Removal)
 * - The root(s) of minimum height tree are the "centroid" of the tree.
 * - Repeatedly remove leaf nodes (degree 1) layer by layer.
 * - The last 1 or 2 remaining nodes are the answer.
 *
 * Time: O(n)   Space: O(n)
 */
public class MinimumHeightTrees {

    public List<Integer> findMinHeightTrees(int n, int[][] edges) {
        if (n == 1) return Collections.singletonList(0);

        List<Set<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new HashSet<>());

        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }

        Queue<Integer> leaves = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (adj.get(i).size() == 1) leaves.offer(i);
        }

        int remaining = n;
        while (remaining > 2) {
            int leafCount = leaves.size();
            remaining -= leafCount;
            Queue<Integer> newLeaves = new LinkedList<>();
            for (int i = 0; i < leafCount; i++) {
                int leaf = leaves.poll();
                int neighbor = adj.get(leaf).iterator().next();
                adj.get(neighbor).remove(leaf);
                if (adj.get(neighbor).size() == 1) newLeaves.offer(neighbor);
            }
            leaves = newLeaves;
        }

        return new ArrayList<>(leaves);
    }

    public static void main(String[] args) {
        MinimumHeightTrees sol = new MinimumHeightTrees();
        System.out.println(sol.findMinHeightTrees(4, new int[][]{{1,0},{1,2},{1,3}})); // [1]
        System.out.println(sol.findMinHeightTrees(6, new int[][]{{3,0},{3,1},{3,2},{3,4},{5,4}})); // [3, 4]
    }
}
