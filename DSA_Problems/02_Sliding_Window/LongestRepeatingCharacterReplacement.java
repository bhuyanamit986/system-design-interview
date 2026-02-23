/**
 * LeetCode 424: Longest Repeating Character Replacement
 *
 * APPROACH: Sliding Window + Max Frequency Tracking
 * - Maintain a window where (windowSize - maxFreqInWindow) <= k.
 * - This means we can replace at most k characters to make all chars the same.
 * - If condition breaks, shrink from left.
 * - Key insight: maxFreq never needs to decrease — we only care about expanding the answer.
 *
 * Time: O(n)   Space: O(26) = O(1)
 */
public class LongestRepeatingCharacterReplacement {

    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0, maxFreq = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);

            int windowSize = right - left + 1;
            if (windowSize - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        LongestRepeatingCharacterReplacement sol = new LongestRepeatingCharacterReplacement();
        System.out.println(sol.characterReplacement("ABAB", 2));    // 4
        System.out.println(sol.characterReplacement("AABABBA", 1)); // 4
    }
}
