import java.util.*;

/**
 * LeetCode 127: Word Ladder
 *
 * APPROACH: BFS — shortest transformation sequence
 * - Each word is a node. Two words are connected if they differ by exactly 1 character.
 * - BFS from beginWord finds shortest path to endWord.
 * - Optimization: for each word, try all 26 characters at each position instead of
 *   comparing all pairs (O(n * wordLen * 26) vs O(n^2 * wordLen)).
 *
 * Time: O(n * L * 26)  where n = word count, L = word length
 * Space: O(n * L)
 */
public class WordLadder {

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) return 0;

        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        wordSet.remove(beginWord);
        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                char[] word = queue.poll().toCharArray();
                for (int j = 0; j < word.length; j++) {
                    char original = word[j];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        word[j] = c;
                        String next = new String(word);
                        if (next.equals(endWord)) return level + 1;
                        if (wordSet.contains(next)) {
                            wordSet.remove(next);
                            queue.offer(next);
                        }
                    }
                    word[j] = original;
                }
            }
            level++;
        }

        return 0;
    }

    public static void main(String[] args) {
        WordLadder sol = new WordLadder();
        System.out.println(sol.ladderLength("hit", "cog",
            Arrays.asList("hot","dot","dog","lot","log","cog"))); // 5
        System.out.println(sol.ladderLength("hit", "cog",
            Arrays.asList("hot","dot","dog","lot","log")));       // 0
    }
}
