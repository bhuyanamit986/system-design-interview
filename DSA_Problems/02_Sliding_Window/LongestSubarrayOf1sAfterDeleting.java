/**
 * LeetCode 1493: Longest Subarray of 1's After Deleting One Element
 *
 * APPROACH: Sliding Window allowing at most 1 zero
 * - Maintain a window with at most one 0.
 * - Track count of zeros in window.
 * - When zeros > 1, shrink from left.
 * - Answer is (window size - 1) since we must delete one element.
 *
 * Time: O(n)   Space: O(1)
 */
public class LongestSubarrayOf1sAfterDeleting {

    public int longestSubarray(int[] nums) {
        int left = 0, zeros = 0, maxLen = 0;

        for (int right = 0; right < nums.length; right++) {
            if (nums[right] == 0) zeros++;

            while (zeros > 1) {
                if (nums[left] == 0) zeros--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestSubarrayOf1sAfterDeleting sol = new LongestSubarrayOf1sAfterDeleting();
        System.out.println(sol.longestSubarray(new int[]{1, 1, 0, 1}));          // 3
        System.out.println(sol.longestSubarray(new int[]{0, 1, 1, 1, 0, 1, 1, 0, 1})); // 5
        System.out.println(sol.longestSubarray(new int[]{1, 1, 1}));             // 2
    }
}
