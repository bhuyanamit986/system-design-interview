/**
 * LeetCode 8: String to Integer (atoi)
 *
 * APPROACH: Sequential Parsing with Overflow Handling
 * 1. Skip leading whitespace.
 * 2. Determine sign (+/-).
 * 3. Parse digits one by one.
 * 4. Clamp to [Integer.MIN_VALUE, Integer.MAX_VALUE] on overflow.
 *
 * Key edge cases: leading spaces, +/- sign, non-digit characters, overflow.
 *
 * Time: O(n)   Space: O(1)
 */
public class StringToInteger {

    public int myAtoi(String s) {
        int i = 0, n = s.length();

        while (i < n && s.charAt(i) == ' ') i++;

        if (i == n) return 0;

        int sign = 1;
        if (s.charAt(i) == '-' || s.charAt(i) == '+') {
            sign = (s.charAt(i) == '-') ? -1 : 1;
            i++;
        }

        int result = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            int digit = s.charAt(i) - '0';

            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }

            result = result * 10 + digit;
            i++;
        }

        return result * sign;
    }

    public static void main(String[] args) {
        StringToInteger sol = new StringToInteger();
        System.out.println(sol.myAtoi("42"));            // 42
        System.out.println(sol.myAtoi("   -42"));        // -42
        System.out.println(sol.myAtoi("4193 with words")); // 4193
        System.out.println(sol.myAtoi("words and 987")); // 0
        System.out.println(sol.myAtoi("-91283472332"));   // -2147483648
    }
}
