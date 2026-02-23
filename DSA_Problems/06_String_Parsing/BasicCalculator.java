import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 224: Basic Calculator (I) — supports +, -, (, )
 *
 * APPROACH: Stack for Sign Management
 * - Use a stack to handle signs when entering/exiting parentheses.
 * - Current sign = stack top * local sign.
 * - When '(' → push current cumulative sign.
 * - When ')' → pop.
 * - For numbers, accumulate digits and add (number * currentSign) to result.
 *
 * Time: O(n)   Space: O(n)
 */
public class BasicCalculator {

    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        int result = 0, sign = 1, i = 0;

        while (i < s.length()) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                long num = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                result += (int)(sign * num);
                continue;
            } else if (c == '+') {
                sign = stack.peek();
            } else if (c == '-') {
                sign = -stack.peek();
            } else if (c == '(') {
                stack.push(sign);
            } else if (c == ')') {
                stack.pop();
            }
            i++;
        }

        return result;
    }

    public static void main(String[] args) {
        BasicCalculator sol = new BasicCalculator();
        System.out.println(sol.calculate("1 + 1"));             // 2
        System.out.println(sol.calculate(" 2-1 + 2 "));         // 3
        System.out.println(sol.calculate("(1+(4+5+2)-3)+(6+8)")); // 23
    }
}
