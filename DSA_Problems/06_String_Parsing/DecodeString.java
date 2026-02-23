import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 394: Decode String
 *
 * APPROACH: Stack-based Parsing
 * - Use two stacks: one for counts, one for accumulated strings.
 * - When '[' encountered: push current string and count, reset both.
 * - When ']' encountered: pop count and previous string, repeat current string count times and append.
 * - Digits: build multi-digit number.
 * - Letters: append to current string.
 *
 * Time: O(output length)   Space: O(output length)
 */
public class DecodeString {

    public String decodeString(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();
        Deque<StringBuilder> strStack = new ArrayDeque<>();
        StringBuilder current = new StringBuilder();
        int k = 0;

        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                countStack.push(k);
                strStack.push(current);
                current = new StringBuilder();
                k = 0;
            } else if (c == ']') {
                int repeat = countStack.pop();
                StringBuilder prev = strStack.pop();
                String repeated = current.toString();
                for (int i = 0; i < repeat; i++) prev.append(repeated);
                current = prev;
            } else {
                current.append(c);
            }
        }

        return current.toString();
    }

    public static void main(String[] args) {
        DecodeString sol = new DecodeString();
        System.out.println(sol.decodeString("3[a]2[bc]"));     // "aaabcbc"
        System.out.println(sol.decodeString("3[a2[c]]"));      // "accaccacc"
        System.out.println(sol.decodeString("2[abc]3[cd]ef"));  // "abcabccdcdcdef"
    }
}
