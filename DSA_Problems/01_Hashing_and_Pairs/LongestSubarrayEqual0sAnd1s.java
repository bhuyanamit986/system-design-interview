import java.util.HashMap;
import java.util.Map;

/**
 * GFG / LeetCode 525: Contiguous Array — Longest Subarray with Equal 0s and 1s
 *
 * APPROACH: Prefix Sum Transformation + HashMap
 * - Replace 0 with -1 → problem becomes "longest subarray with sum = 0".
 * - Track prefix sum; if the same prefix sum appears at indices i and j,
 *   subarray (i+1..j) has sum 0 → equal 0s and 1s.
 * - Store first occurrence of each prefix sum.
 *
 * Time: O(n)   Space: O(n)
 */
public class LongestSubarrayEqual0sAnd1s {

    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstOccurrence = new HashMap<>();
        firstOccurrence.put(0, -1);
        int prefixSum = 0, maxLen = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += (nums[i] == 0) ? -1 : 1;

            if (firstOccurrence.containsKey(prefixSum)) {
                maxLen = Math.max(maxLen, i - firstOccurrence.get(prefixSum));
            } else {
                firstOccurrence.put(prefixSum, i);
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestSubarrayEqual0sAnd1s sol = new LongestSubarrayEqual0sAnd1s();
        System.out.println(sol.findMaxLength(new int[]{0, 1}));          // 2
        System.out.println(sol.findMaxLength(new int[]{0, 1, 0}));       // 2
        System.out.println(sol.findMaxLength(new int[]{0, 0, 1, 0, 0, 0, 1, 1})); // 6
    }
}
