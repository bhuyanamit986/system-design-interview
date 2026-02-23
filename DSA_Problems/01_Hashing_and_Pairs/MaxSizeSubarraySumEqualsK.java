import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 325: Maximum Size Subarray Sum Equals k
 *
 * APPROACH: Prefix Sum + HashMap (first occurrence)
 * - Track prefix sum. If prefixSum - k was seen at index i, then subarray (i+1..current) has sum k.
 * - Store the FIRST occurrence of each prefix sum to maximize subarray length.
 *
 * Time: O(n)   Space: O(n)
 */
public class MaxSizeSubarraySumEqualsK {

    public int maxSubArrayLen(int[] nums, int k) {
        Map<Integer, Integer> firstOccurrence = new HashMap<>();
        firstOccurrence.put(0, -1);
        int prefixSum = 0, maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];

            if (firstOccurrence.containsKey(prefixSum - k)) {
                maxLen = Math.max(maxLen, i - firstOccurrence.get(prefixSum - k));
            }

            firstOccurrence.putIfAbsent(prefixSum, i);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        MaxSizeSubarraySumEqualsK sol = new MaxSizeSubarraySumEqualsK();
        System.out.println(sol.maxSubArrayLen(new int[]{1, -1, 5, -2, 3}, 3));      // 4 → [1,-1,5,-2]
        System.out.println(sol.maxSubArrayLen(new int[]{-2, -1, 2, 1}, 1));          // 2 → [-1,2]
    }
}
