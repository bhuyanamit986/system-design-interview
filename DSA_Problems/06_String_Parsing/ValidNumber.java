/**
 * LeetCode 65: Valid Number
 *
 * APPROACH: State-tracking Flags
 * - Track: seenDigit, seenDot, seenE
 * - Sign (+/-) is only valid at start or immediately after 'e'/'E'.
 * - Dot is invalid after 'e' or if already seen.
 * - 'e'/'E' requires digits before it and digits after it.
 * - At end, seenDigit must be true.
 *
 * Time: O(n)   Space: O(1)
 */
public class ValidNumber {

    public boolean isNumber(String s) {
        boolean seenDigit = false, seenDot = false, seenE = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                seenDigit = true;
            } else if (c == '.') {
                if (seenDot || seenE) return false;
                seenDot = true;
            } else if (c == 'e' || c == 'E') {
                if (seenE || !seenDigit) return false;
                seenE = true;
                seenDigit = false; // require digits after e
            } else if (c == '+' || c == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') return false;
            } else {
                return false;
            }
        }

        return seenDigit;
    }

    public static void main(String[] args) {
        ValidNumber sol = new ValidNumber();
        String[] valid = {"2", "0089", "-0.1", "+3.14", "4.", "-.9", "2e10", "-90E3", "3e+7", "+6e-1", "53.5e93", "-123.456e789"};
        String[] invalid = {"abc", "1a", "1e", "e3", "99e2.5", "--6", "-+3", "95a54e53"};

        for (String s : valid) System.out.println(s + " → " + sol.isNumber(s));   // all true
        for (String s : invalid) System.out.println(s + " → " + sol.isNumber(s)); // all false
    }
}
