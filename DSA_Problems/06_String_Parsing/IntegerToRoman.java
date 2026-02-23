/**
 * LeetCode 12: Integer to Roman
 *
 * APPROACH: Greedy with Value Table
 * - Define values and their Roman representations in descending order.
 * - Include subtractive forms (900=CM, 400=CD, 90=XC, 40=XL, 9=IX, 4=IV).
 * - Greedily subtract the largest possible value and append the symbol.
 *
 * Time: O(1) — bounded by 13 symbols and max value 3999
 * Space: O(1)
 */
public class IntegerToRoman {

    public String intToRoman(int num) {
        int[] values =    {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                sb.append(symbols[i]);
                num -= values[i];
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        IntegerToRoman sol = new IntegerToRoman();
        System.out.println(sol.intToRoman(3));    // "III"
        System.out.println(sol.intToRoman(58));   // "LVIII"
        System.out.println(sol.intToRoman(1994)); // "MCMXCIV"
    }
}
