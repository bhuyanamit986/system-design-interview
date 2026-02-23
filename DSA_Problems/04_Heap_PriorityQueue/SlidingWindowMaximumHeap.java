import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * LeetCode 239: Sliding Window Maximum (Heap version)
 *
 * APPROACH: Max-Heap with Lazy Deletion
 * - Use a max-heap storing (value, index) pairs.
 * - For each window position, add the new element.
 * - Peek at the top: if its index is outside the window, remove it (lazy deletion).
 * - The valid top is the maximum for the current window.
 *
 * Time: O(n log n)   Space: O(n)
 * Note: The monotonic deque approach (see SlidingWindowMaximum.java) is O(n).
 */
public class SlidingWindowMaximumHeap {

    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> b[0] != a[0] ? b[0] - a[0] : b[1] - a[1]);

        for (int i = 0; i < n; i++) {
            maxHeap.offer(new int[]{nums[i], i});

            while (maxHeap.peek()[1] < i - k + 1) {
                maxHeap.poll();
            }

            if (i >= k - 1) {
                result[i - k + 1] = maxHeap.peek()[0];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        SlidingWindowMaximumHeap sol = new SlidingWindowMaximumHeap();
        System.out.println(Arrays.toString(
            sol.maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7}, 3)));
        // [3, 3, 5, 5, 6, 7]
    }
}
