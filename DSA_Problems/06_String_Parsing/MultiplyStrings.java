/**
 * LeetCode 43: Multiply Strings
 *
 * APPROACH: Grade-school Multiplication
 * - num1[i] * num2[j] contributes to position [i+j, i+j+1] in the result array.
 * - Use an array of size (m+n) to accumulate partial products.
 * - Handle carry propagation.
 * - Skip leading zeros.
 *
 * Time: O(m * n)   Space: O(m + n)
 */
public class MultiplyStrings {

    public String multiply(String num1, String num2) {
        int m = num1.length(), n = num2.length();
        int[] result = new int[m + n];

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int product = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int p1 = i + j, p2 = i + j + 1;
                int sum = product + result[p2];

                result[p2] = sum % 10;
                result[p1] += sum / 10;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int digit : result) {
            if (sb.length() == 0 && digit == 0) continue;
            sb.append(digit);
        }

        return sb.length() == 0 ? "0" : sb.toString();
    }

    public static void main(String[] args) {
        MultiplyStrings sol = new MultiplyStrings();
        System.out.println(sol.multiply("2", "3"));       // "6"
        System.out.println(sol.multiply("123", "456"));   // "56088"
        System.out.println(sol.multiply("0", "52"));      // "0"
    }
}
