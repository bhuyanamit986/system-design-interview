import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 76: Minimum Window Substring
 *
 * APPROACH: Variable Sliding Window + Frequency Map
 * - Use two maps: one for target t, one for current window.
 * - Track how many characters are "satisfied" (window freq >= target freq).
 * - Expand right to satisfy all characters. Once valid, shrink left to minimize.
 *
 * Time: O(|s| + |t|)   Space: O(|s| + |t|)
 */
public class MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";

        Map<Character, Integer> need = new HashMap<>();
        for (char c : t.toCharArray()) need.merge(c, 1, Integer::sum);

        Map<Character, Integer> window = new HashMap<>();
        int have = 0, required = need.size();
        int left = 0, minLen = Integer.MAX_VALUE, minStart = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            window.merge(c, 1, Integer::sum);

            if (need.containsKey(c) && window.get(c).intValue() == need.get(c).intValue()) {
                have++;
            }

            while (have == required) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minStart = left;
                }
                char leftChar = s.charAt(left);
                window.merge(leftChar, -1, Integer::sum);
                if (need.containsKey(leftChar) && window.get(leftChar) < need.get(leftChar)) {
                    have--;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }

    public static void main(String[] args) {
        MinimumWindowSubstring sol = new MinimumWindowSubstring();
        System.out.println(sol.minWindow("ADOBECODEBANC", "ABC")); // "BANC"
        System.out.println(sol.minWindow("a", "a"));               // "a"
        System.out.println(sol.minWindow("a", "aa"));              // ""
    }
}
