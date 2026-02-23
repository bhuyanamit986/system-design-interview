import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 1091: Shortest Path in Binary Matrix
 *
 * APPROACH: BFS (8-directional)
 * - Standard BFS from top-left (0,0) to bottom-right (n-1,n-1).
 * - Move in 8 directions. Only traverse cells with value 0.
 * - BFS guarantees shortest path in unweighted graph.
 *
 * Time: O(n^2)   Space: O(n^2)
 */
public class ShortestPathBinaryMatrix {

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] != 0 || grid[n-1][n-1] != 0) return -1;

        int[][] dirs = {{0,1},{0,-1},{1,0},{-1,0},{1,1},{1,-1},{-1,1},{-1,-1}};
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0});
        grid[0][0] = 1;

        int pathLen = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                if (cell[0] == n - 1 && cell[1] == n - 1) return pathLen;

                for (int[] d : dirs) {
                    int nr = cell[0] + d[0], nc = cell[1] + d[1];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0) {
                        grid[nr][nc] = 1;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            pathLen++;
        }

        return -1;
    }

    public static void main(String[] args) {
        ShortestPathBinaryMatrix sol = new ShortestPathBinaryMatrix();
        System.out.println(sol.shortestPathBinaryMatrix(new int[][]{
            {0,1},{1,0}})); // 2
        System.out.println(sol.shortestPathBinaryMatrix(new int[][]{
            {0,0,0},{1,1,0},{1,1,0}})); // 4
    }
}
