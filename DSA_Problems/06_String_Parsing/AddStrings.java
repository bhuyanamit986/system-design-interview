/**
 * LeetCode 415: Add Strings
 *
 * APPROACH: Elementary Addition from Right to Left
 * - Start from the last digit of both strings.
 * - Add digits + carry. Append result digit, compute new carry.
 * - Continue until both strings are processed and carry is 0.
 * - Reverse the result.
 *
 * Time: O(max(m, n))   Space: O(max(m, n))
 */
public class AddStrings {

    public String addStrings(String num1, String num2) {
        StringBuilder sb = new StringBuilder();
        int i = num1.length() - 1, j = num2.length() - 1, carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += num1.charAt(i--) - '0';
            if (j >= 0) sum += num2.charAt(j--) - '0';
            sb.append(sum % 10);
            carry = sum / 10;
        }

        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        AddStrings sol = new AddStrings();
        System.out.println(sol.addStrings("11", "123"));    // "134"
        System.out.println(sol.addStrings("456", "77"));    // "533"
        System.out.println(sol.addStrings("0", "0"));       // "0"
        System.out.println(sol.addStrings("999", "1"));     // "1000"
    }
}
