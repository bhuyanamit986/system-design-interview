/**
 * LeetCode 200: Number of Islands
 *
 * APPROACH: BFS / DFS Flood Fill
 * - Iterate grid. When '1' found, increment count and BFS/DFS to mark all connected '1's as visited.
 * - Each connected component of '1's is one island.
 *
 * Time: O(m * n)   Space: O(m * n) for BFS queue in worst case
 */
import java.util.LinkedList;
import java.util.Queue;

public class NumberOfIslands {

    private static final int[][] DIRS = {{0,1},{0,-1},{1,0},{-1,0}};

    public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    bfs(grid, i, j, m, n);
                }
            }
        }

        return count;
    }

    private void bfs(char[][] grid, int r, int c, int m, int n) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{r, c});
        grid[r][c] = '0';

        while (!queue.isEmpty()) {
            int[] cell = queue.poll();
            for (int[] d : DIRS) {
                int nr = cell[0] + d[0], nc = cell[1] + d[1];
                if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == '1') {
                    grid[nr][nc] = '0';
                    queue.offer(new int[]{nr, nc});
                }
            }
        }
    }

    public static void main(String[] args) {
        NumberOfIslands sol = new NumberOfIslands();
        char[][] grid = {
            {'1','1','1','1','0'},
            {'1','1','0','1','0'},
            {'1','1','0','0','0'},
            {'0','0','0','0','0'}
        };
        System.out.println(sol.numIslands(grid)); // 1
    }
}
