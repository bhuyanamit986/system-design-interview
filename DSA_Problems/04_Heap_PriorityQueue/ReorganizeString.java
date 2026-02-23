import java.util.PriorityQueue;

/**
 * LeetCode 767: Reorganize String
 *
 * APPROACH: Greedy with Max-Heap
 * - Count character frequencies.
 * - Use max-heap to always place the most frequent character.
 * - After placing a character, keep it aside (prev) and place the next most frequent.
 * - Put prev back in heap for next round.
 * - If any character has freq > (n+1)/2, impossible.
 *
 * Time: O(n log 26) = O(n)   Space: O(26) = O(1)
 */
public class ReorganizeString {

    public String reorganizeString(String s) {
        int[] freq = new int[26];
        for (char c : s.toCharArray()) freq[c - 'a']++;

        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                if (freq[i] > (s.length() + 1) / 2) return "";
                maxHeap.offer(new int[]{i, freq[i]});
            }
        }

        StringBuilder sb = new StringBuilder();
        while (maxHeap.size() >= 2) {
            int[] first = maxHeap.poll();
            int[] second = maxHeap.poll();

            sb.append((char)(first[0] + 'a'));
            sb.append((char)(second[0] + 'a'));

            if (--first[1] > 0) maxHeap.offer(first);
            if (--second[1] > 0) maxHeap.offer(second);
        }

        if (!maxHeap.isEmpty()) {
            sb.append((char)(maxHeap.poll()[0] + 'a'));
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        ReorganizeString sol = new ReorganizeString();
        System.out.println(sol.reorganizeString("aab"));  // "aba"
        System.out.println(sol.reorganizeString("aaab")); // ""
    }
}
