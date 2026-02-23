import java.util.*;

/**
 * LeetCode 207: Course Schedule
 *
 * APPROACH: Topological Sort (Kahn's BFS)
 * - Build adjacency list and in-degree array.
 * - Start BFS from nodes with in-degree 0.
 * - Process each node, reduce in-degree of neighbors. Add to queue when in-degree becomes 0.
 * - If all nodes processed → no cycle → can finish.
 *
 * Time: O(V + E)   Space: O(V + E)
 */
public class CourseSchedule {

    public boolean canFinish(int numCourses, int[][] prerequisites) {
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

        int processed = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            processed++;
            for (int next : adj.get(course)) {
                if (--inDegree[next] == 0) queue.offer(next);
            }
        }

        return processed == numCourses;
    }

    public static void main(String[] args) {
        CourseSchedule sol = new CourseSchedule();
        System.out.println(sol.canFinish(2, new int[][]{{1,0}}));         // true
        System.out.println(sol.canFinish(2, new int[][]{{1,0},{0,1}}));   // false (cycle)
    }
}
