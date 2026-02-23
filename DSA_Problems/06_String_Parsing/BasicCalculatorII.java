import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 227: Basic Calculator II — supports +, -, *, /
 *
 * APPROACH: Stack with Deferred Evaluation
 * - Track the previous operator and current number.
 * - When operator is + or -, push number (with sign) to stack.
 * - When operator is * or /, pop top, compute, push result.
 * - At end, sum all stack values.
 *
 * Time: O(n)   Space: O(n)
 */
public class BasicCalculatorII {

    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>();
        int num = 0;
        char prevOp = '+';

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                num = num * 10 + (c - '0');
            }

            if ((!Character.isDigit(c) && c != ' ') || i == s.length() - 1) {
                switch (prevOp) {
                    case '+': stack.push(num); break;
                    case '-': stack.push(-num); break;
                    case '*': stack.push(stack.pop() * num); break;
                    case '/': stack.push(stack.pop() / num); break;
                }
                prevOp = c;
                num = 0;
            }
        }

        int result = 0;
        for (int val : stack) result += val;
        return result;
    }

    public static void main(String[] args) {
        BasicCalculatorII sol = new BasicCalculatorII();
        System.out.println(sol.calculate("3+2*2"));   // 7
        System.out.println(sol.calculate(" 3/2 "));   // 1
        System.out.println(sol.calculate(" 3+5 / 2 ")); // 5
    }
}
