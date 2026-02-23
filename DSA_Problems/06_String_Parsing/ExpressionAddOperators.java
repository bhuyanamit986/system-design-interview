import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 282: Expression Add Operators
 *
 * APPROACH: Backtracking
 * - Try inserting +, -, * between digits at every position.
 * - Track: current evaluation value, previous operand (needed for multiplication precedence).
 * - For multiplication: undo the last addition/subtraction, then apply multiplication.
 * - Handle multi-digit numbers but skip numbers with leading zeros.
 *
 * Time: O(4^n)   Space: O(n) recursion depth
 */
public class ExpressionAddOperators {

    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        backtrack(result, num, target, new StringBuilder(), 0, 0, 0);
        return result;
    }

    private void backtrack(List<String> result, String num, int target,
                           StringBuilder expr, int index, long eval, long prevOperand) {
        if (index == num.length()) {
            if (eval == target) result.add(expr.toString());
            return;
        }

        for (int i = index; i < num.length(); i++) {
            if (i > index && num.charAt(index) == '0') break; // no leading zeros

            long operand = Long.parseLong(num.substring(index, i + 1));
            int len = expr.length();

            if (index == 0) {
                expr.append(operand);
                backtrack(result, num, target, expr, i + 1, operand, operand);
                expr.setLength(len);
            } else {
                // Addition
                expr.append('+').append(operand);
                backtrack(result, num, target, expr, i + 1, eval + operand, operand);
                expr.setLength(len);

                // Subtraction
                expr.append('-').append(operand);
                backtrack(result, num, target, expr, i + 1, eval - operand, -operand);
                expr.setLength(len);

                // Multiplication — undo prev, apply prev * operand
                expr.append('*').append(operand);
                backtrack(result, num, target, expr, i + 1,
                    eval - prevOperand + prevOperand * operand,
                    prevOperand * operand);
                expr.setLength(len);
            }
        }
    }

    public static void main(String[] args) {
        ExpressionAddOperators sol = new ExpressionAddOperators();
        System.out.println(sol.addOperators("123", 6));   // ["1+2+3", "1*2*3"]
        System.out.println(sol.addOperators("232", 8));   // ["2+3*2", "2*3+2"]
        System.out.println(sol.addOperators("3456237490", 9191)); // []
    }
}
