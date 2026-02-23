import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 1695: Maximum Erasure Value
 *
 * APPROACH: Sliding Window + HashSet
 * - Find the maximum sum subarray with all unique elements.
 * - Expand window right, add to sum. If duplicate found, shrink from left.
 * - Track max sum of the valid window.
 *
 * Time: O(n)   Space: O(n)
 */
public class MaximumErasureValue {

    public int maximumUniqueSubarray(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int left = 0, maxSum = 0, currentSum = 0;

        for (int right = 0; right < nums.length; right++) {
            while (seen.contains(nums[right])) {
                seen.remove(nums[left]);
                currentSum -= nums[left];
                left++;
            }
            seen.add(nums[right]);
            currentSum += nums[right];
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        MaximumErasureValue sol = new MaximumErasureValue();
        System.out.println(sol.maximumUniqueSubarray(new int[]{4, 2, 4, 5, 6})); // 17
        System.out.println(sol.maximumUniqueSubarray(new int[]{5, 2, 1, 2, 5, 2, 1, 2, 5})); // 8
    }
}
