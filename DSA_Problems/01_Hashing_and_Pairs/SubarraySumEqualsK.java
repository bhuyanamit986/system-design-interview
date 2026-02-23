import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 560: Subarray Sum Equals K
 *
 * APPROACH: Prefix Sum + HashMap
 * - Maintain running prefix sum.
 * - If prefixSum - k exists in the map, those many subarrays end at current index with sum = k.
 * - Store frequency of each prefix sum in HashMap.
 *
 * Time: O(n)   Space: O(n)
 */
public class SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        int sum = 0, count = 0;

        for (int num : nums) {
            sum += num;
            count += prefixCount.getOrDefault(sum - k, 0);
            prefixCount.merge(sum, 1, Integer::sum);
        }

        return count;
    }

    public static void main(String[] args) {
        SubarraySumEqualsK sol = new SubarraySumEqualsK();
        System.out.println(sol.subarraySum(new int[]{1, 1, 1}, 2));       // 2
        System.out.println(sol.subarraySum(new int[]{1, 2, 3}, 3));       // 2
        System.out.println(sol.subarraySum(new int[]{1, -1, 0}, 0));      // 3
    }
}
