import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 438: Find All Anagrams in a String
 *
 * APPROACH: Sliding Window with Frequency Array
 * - Maintain a window of size p.length() over string s.
 * - Use a frequency array (size 26) for p and compare with the window's frequency.
 * - Track "matches" (number of characters with matching frequency) to avoid O(26) comparison each step.
 *
 * Time: O(n)   Space: O(1) — fixed size arrays
 */
public class FindAllAnagrams {

    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (s.length() < p.length()) return result;

        int[] pCount = new int[26];
        int[] sCount = new int[26];

        for (char c : p.toCharArray()) pCount[c - 'a']++;
        
        int windowSize = p.length();
        int matches = 0;

        for (int i = 0; i < 26; i++) {
            if (pCount[i] == 0) matches++;
        }

        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            sCount[idx]++;
            if (sCount[idx] == pCount[idx]) matches++;
            else if (sCount[idx] == pCount[idx] + 1) matches--;

            if (i >= windowSize) {
                int leftIdx = s.charAt(i - windowSize) - 'a';
                sCount[leftIdx]--;
                if (sCount[leftIdx] == pCount[leftIdx]) matches++;
                else if (sCount[leftIdx] == pCount[leftIdx] - 1) matches--;
            }

            if (matches == 26) {
                result.add(i - windowSize + 1);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        FindAllAnagrams sol = new FindAllAnagrams();
        System.out.println(sol.findAnagrams("cbaebabacd", "abc")); // [0, 6]
        System.out.println(sol.findAnagrams("abab", "ab"));        // [0, 1, 2]
    }
}
