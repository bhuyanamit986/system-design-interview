import java.util.*;

/**
 * LeetCode 210: Course Schedule II
 *
 * APPROACH: Topological Sort (Kahn's BFS) — return the ordering
 * - Same as Course Schedule I but collect nodes in BFS order.
 * - If cycle exists (not all nodes processed), return empty array.
 *
 * Time: O(V + E)   Space: O(V + E)
 */
public class CourseScheduleII {

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());

        for (int[] pre : prerequisites) {
            adj.get(pre[1]).add(pre[0]);
            inDegree[pre[0]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) queue.offer(i);
        }

        int[] order = new int[numCourses];
        int idx = 0;

        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[idx++] = course;
            for (int next : adj.get(course)) {
                if (--inDegree[next] == 0) queue.offer(next);
            }
        }

        return idx == numCourses ? order : new int[0];
    }

    public static void main(String[] args) {
        CourseScheduleII sol = new CourseScheduleII();
        System.out.println(Arrays.toString(sol.findOrder(4, new int[][]{{1,0},{2,0},{3,1},{3,2}})));
        // [0, 1, 2, 3] or [0, 2, 1, 3]
        System.out.println(Arrays.toString(sol.findOrder(2, new int[][]{{1,0},{0,1}})));
        // [] (cycle)
    }
}
