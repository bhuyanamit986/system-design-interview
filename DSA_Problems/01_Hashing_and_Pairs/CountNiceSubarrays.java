import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 1248: Count Number of Nice Subarrays
 *
 * APPROACH: Prefix Sum on Odd Count + HashMap
 * - Replace each element: odd → 1, even → 0.
 * - Problem reduces to "Subarray Sum Equals K" where k = number of odd numbers needed.
 * - Use prefix sum of odd counts and HashMap to count subarrays with exactly k odds.
 *
 * Time: O(n)   Space: O(n)
 */
public class CountNiceSubarrays {

    public int numberOfSubarrays(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();
        prefixCount.put(0, 1);
        int oddCount = 0, result = 0;

        for (int num : nums) {
            oddCount += (num & 1);
            result += prefixCount.getOrDefault(oddCount - k, 0);
            prefixCount.merge(oddCount, 1, Integer::sum);
        }

        return result;
    }

    public static void main(String[] args) {
        CountNiceSubarrays sol = new CountNiceSubarrays();
        System.out.println(sol.numberOfSubarrays(new int[]{1, 1, 2, 1, 1}, 3)); // 2
        System.out.println(sol.numberOfSubarrays(new int[]{2, 4, 6}, 1));        // 0
        System.out.println(sol.numberOfSubarrays(new int[]{2, 2, 2, 1, 2, 2, 1, 2, 2, 2}, 2)); // 16
    }
}
