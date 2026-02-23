import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 930: Binary Subarrays With Sum
 *
 * APPROACH: Prefix Sum + HashMap (or AtMost trick)
 * - This is equivalent to "Subarray Sum Equals K" with a binary array.
 * - Prefix sum approach: count prefix sums, look up (prefixSum - goal).
 *
 * Alternative: atMost(goal) - atMost(goal - 1) using sliding window.
 *
 * Time: O(n)   Space: O(n)
 */
public class BinarySubarraysWithSum {

    public int numSubarraysWithSum(int[] nums, int goal) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        int sum = 0, count = 0;

        for (int num : nums) {
            sum += num;
            count += prefixCount.getOrDefault(sum - goal, 0);
            prefixCount.merge(sum, 1, Integer::sum);
        }

        return count;
    }

    public int numSubarraysWithSumSlidingWindow(int[] nums, int goal) {
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    private int atMost(int[] nums, int goal) {
        if (goal < 0) return 0;
        int left = 0, sum = 0, count = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum > goal) {
                sum -= nums[left++];
            }
            count += right - left + 1;
        }

        return count;
    }

    public static void main(String[] args) {
        BinarySubarraysWithSum sol = new BinarySubarraysWithSum();
        System.out.println(sol.numSubarraysWithSum(new int[]{1, 0, 1, 0, 1}, 2)); // 4
        System.out.println(sol.numSubarraysWithSum(new int[]{0, 0, 0, 0, 0}, 0)); // 15
        System.out.println(sol.numSubarraysWithSumSlidingWindow(new int[]{1, 0, 1, 0, 1}, 2)); // 4
    }
}
