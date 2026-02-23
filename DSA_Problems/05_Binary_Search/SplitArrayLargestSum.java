/**
 * LeetCode 410: Split Array Largest Sum
 *
 * APPROACH: Binary Search on Answer
 * - Search space: [max(nums), sum(nums)]
 * - For a given max sum, greedily split the array: start new subarray when adding
 *   the next element would exceed the limit.
 * - Count the subarrays needed. If <= k subarrays suffice, the max sum is feasible.
 * - Binary search for the minimum feasible max sum.
 *
 * Time: O(n * log(sum - max))   Space: O(1)
 */
public class SplitArrayLargestSum {

    public int splitArray(int[] nums, int k) {
        int lo = 0, hi = 0;
        for (int num : nums) {
            lo = Math.max(lo, num);
            hi += num;
        }

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canSplit(nums, k, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    private boolean canSplit(int[] nums, int k, int maxSum) {
        int splits = 1, currentSum = 0;
        for (int num : nums) {
            if (currentSum + num > maxSum) {
                splits++;
                currentSum = 0;
            }
            currentSum += num;
        }
        return splits <= k;
    }

    public static void main(String[] args) {
        SplitArrayLargestSum sol = new SplitArrayLargestSum();
        System.out.println(sol.splitArray(new int[]{7,2,5,10,8}, 2)); // 18
        System.out.println(sol.splitArray(new int[]{1,2,3,4,5}, 2)); // 9
        System.out.println(sol.splitArray(new int[]{1,4,4}, 3));      // 4
    }
}
