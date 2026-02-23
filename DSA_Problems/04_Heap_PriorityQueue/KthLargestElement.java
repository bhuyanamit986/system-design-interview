import java.util.PriorityQueue;

/**
 * LeetCode 215: Kth Largest Element in an Array
 *
 * APPROACH 1: Min-Heap of size K
 * - Maintain a min-heap of size k. After processing all elements, top is the kth largest.
 * Time: O(n log k)
 *
 * APPROACH 2: QuickSelect (average O(n), worst O(n^2))
 * - Partition like QuickSort. If pivot lands at n-k, we found the answer.
 *
 * Both approaches shown below.
 */
public class KthLargestElement {

    public int findKthLargestHeap(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) minHeap.poll();
        }
        return minHeap.peek();
    }

    public int findKthLargestQuickSelect(int[] nums, int k) {
        int target = nums.length - k;
        return quickSelect(nums, 0, nums.length - 1, target);
    }

    private int quickSelect(int[] nums, int lo, int hi, int target) {
        int pivot = nums[hi];
        int storeIdx = lo;

        for (int i = lo; i < hi; i++) {
            if (nums[i] <= pivot) {
                swap(nums, i, storeIdx++);
            }
        }
        swap(nums, storeIdx, hi);

        if (storeIdx == target) return nums[storeIdx];
        if (storeIdx < target) return quickSelect(nums, storeIdx + 1, hi, target);
        return quickSelect(nums, lo, storeIdx - 1, target);
    }

    private void swap(int[] nums, int i, int j) {
        int tmp = nums[i]; nums[i] = nums[j]; nums[j] = tmp;
    }

    public static void main(String[] args) {
        KthLargestElement sol = new KthLargestElement();
        System.out.println(sol.findKthLargestHeap(new int[]{3,2,1,5,6,4}, 2));        // 5
        System.out.println(sol.findKthLargestQuickSelect(new int[]{3,2,3,1,2,4,5,5,6}, 4)); // 4
    }
}
