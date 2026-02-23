import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * LeetCode 502: IPO (Maximize Capital)
 *
 * APPROACH: Greedy with Two Heaps (Sort + Max-Heap)
 * - Sort projects by minimum capital required.
 * - Use a max-heap for profits of projects we can currently afford.
 * - For each of k rounds:
 *   1. Add all projects whose capital requirement <= current capital to the max-heap.
 *   2. Pick the most profitable project from the heap.
 *   3. Add that profit to our capital.
 *
 * Time: O(n log n)   Space: O(n)
 */
public class IPO {

    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        int[][] projects = new int[n][2];
        for (int i = 0; i < n; i++) {
            projects[i] = new int[]{capital[i], profits[i]};
        }
        Arrays.sort(projects, (a, b) -> a[0] - b[0]);

        PriorityQueue<Integer> maxProfit = new PriorityQueue<>((a, b) -> b - a);
        int idx = 0;

        for (int i = 0; i < k; i++) {
            while (idx < n && projects[idx][0] <= w) {
                maxProfit.offer(projects[idx][1]);
                idx++;
            }
            if (maxProfit.isEmpty()) break;
            w += maxProfit.poll();
        }

        return w;
    }

    public static void main(String[] args) {
        IPO sol = new IPO();
        System.out.println(sol.findMaximizedCapital(2, 0,
            new int[]{1,2,3}, new int[]{0,1,1})); // 4
        System.out.println(sol.findMaximizedCapital(3, 0,
            new int[]{1,2,3}, new int[]{0,1,2})); // 6
    }
}
