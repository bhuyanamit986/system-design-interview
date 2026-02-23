import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 992: Subarrays with K Different Integers
 *
 * APPROACH: Exactly K = AtMost(K) - AtMost(K-1)
 * - Counting "exactly K distinct" directly is hard.
 * - atMost(K) counts subarrays with at most K distinct integers using sliding window.
 * - exactlyK(K) = atMost(K) - atMost(K-1).
 *
 * Time: O(n)   Space: O(n)
 */
public class SubarraysWithKDistinct {

    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    private int atMost(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0, count = 0;

        for (int right = 0; right < nums.length; right++) {
            freq.merge(nums[right], 1, Integer::sum);

            while (freq.size() > k) {
                int leftVal = nums[left];
                freq.merge(leftVal, -1, Integer::sum);
                if (freq.get(leftVal) == 0) freq.remove(leftVal);
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }

    public static void main(String[] args) {
        SubarraysWithKDistinct sol = new SubarraysWithKDistinct();
        System.out.println(sol.subarraysWithKDistinct(new int[]{1, 2, 1, 2, 3}, 2)); // 7
        System.out.println(sol.subarraysWithKDistinct(new int[]{1, 2, 1, 3, 4}, 3)); // 3
    }
}
