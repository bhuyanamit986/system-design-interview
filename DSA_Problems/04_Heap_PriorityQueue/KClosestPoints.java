import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * LeetCode 973: K Closest Points to Origin
 *
 * APPROACH: Max-Heap of size K
 * - Use max-heap ordered by distance. Keep at most k points.
 * - When heap size > k, remove the farthest point (heap top).
 * - Remaining k points are the closest.
 *
 * Time: O(n log k)   Space: O(k)
 */
public class KClosestPoints {

    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> (b[0]*b[0] + b[1]*b[1]) - (a[0]*a[0] + a[1]*a[1]));

        for (int[] p : points) {
            maxHeap.offer(p);
            if (maxHeap.size() > k) maxHeap.poll();
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) result[i] = maxHeap.poll();
        return result;
    }

    public static void main(String[] args) {
        KClosestPoints sol = new KClosestPoints();
        int[][] res = sol.kClosest(new int[][]{{3,3},{5,-1},{-2,4}}, 2);
        for (int[] p : res) System.out.println(Arrays.toString(p));
        // [3,3] and [-2,4]
    }
}
