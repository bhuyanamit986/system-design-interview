import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 523: Continuous Subarray Sum (multiple of K)
 *
 * APPROACH: Prefix Sum Modulo + HashMap
 * - If prefixSum[j] % k == prefixSum[i] % k, then sum(i+1..j) is divisible by k.
 * - Store the first index where each remainder appears.
 * - Subarray length must be >= 2, so check j - i >= 2.
 *
 * Time: O(n)   Space: O(min(n, k))
 */
public class ContinuousSubarraySum {

    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> remainderIndex = new HashMap<>();
        remainderIndex.put(0, -1);
        int prefixSum = 0;

        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
            int remainder = prefixSum % k;

            if (remainderIndex.containsKey(remainder)) {
                if (i - remainderIndex.get(remainder) >= 2) {
                    return true;
                }
            } else {
                remainderIndex.put(remainder, i);
            }
        }

        return false;
    }

    public static void main(String[] args) {
        ContinuousSubarraySum sol = new ContinuousSubarraySum();
        System.out.println(sol.checkSubarraySum(new int[]{23, 2, 4, 6, 7}, 6));  // true  [2,4]
        System.out.println(sol.checkSubarraySum(new int[]{23, 2, 6, 4, 7}, 6));  // true  [23,2,6,4,7]
        System.out.println(sol.checkSubarraySum(new int[]{23, 2, 6, 4, 7}, 13)); // false
    }
}
