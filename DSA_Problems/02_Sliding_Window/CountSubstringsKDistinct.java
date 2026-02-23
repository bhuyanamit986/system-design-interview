import java.util.HashMap;
import java.util.Map;

/**
 * Count Number of Substrings with Exactly K Distinct Characters
 *
 * APPROACH: AtMost(K) - AtMost(K-1) trick (same pattern as Subarrays with K Distinct)
 * - atMost(k) counts substrings with at most k distinct characters.
 * - exactly(k) = atMost(k) - atMost(k-1).
 *
 * Time: O(n)   Space: O(k)
 */
public class CountSubstringsKDistinct {

    public long countSubstrings(String s, int k) {
        return atMost(s, k) - atMost(s, k - 1);
    }

    private long atMost(String s, int k) {
        if (k <= 0) return 0;
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0;
        long count = 0;

        for (int right = 0; right < s.length(); right++) {
            freq.merge(s.charAt(right), 1, Integer::sum);

            while (freq.size() > k) {
                char leftChar = s.charAt(left);
                freq.merge(leftChar, -1, Integer::sum);
                if (freq.get(leftChar) == 0) freq.remove(leftChar);
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }

    public static void main(String[] args) {
        CountSubstringsKDistinct sol = new CountSubstringsKDistinct();
        System.out.println(sol.countSubstrings("aba", 2));    // 3 → "ab","ba","aba"
        System.out.println(sol.countSubstrings("abaaca", 1)); // 7
    }
}
