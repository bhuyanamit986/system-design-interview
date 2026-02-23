import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 13: Roman to Integer
 *
 * APPROACH: Right-to-Left Scan
 * - Map each Roman character to its value.
 * - Scan right to left. If current value < previous value, subtract it (subtractive rule like IV=4).
 * - Otherwise, add it.
 *
 * Time: O(n)   Space: O(1)
 */
public class RomanToInteger {

    public int romanToInt(String s) {
        Map<Character, Integer> map = new HashMap<>();
        map.put('I', 1); map.put('V', 5); map.put('X', 10);
        map.put('L', 50); map.put('C', 100); map.put('D', 500); map.put('M', 1000);

        int result = 0, prev = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            int curr = map.get(s.charAt(i));
            if (curr < prev) {
                result -= curr;
            } else {
                result += curr;
            }
            prev = curr;
        }

        return result;
    }

    public static void main(String[] args) {
        RomanToInteger sol = new RomanToInteger();
        System.out.println(sol.romanToInt("III"));     // 3
        System.out.println(sol.romanToInt("LVIII"));   // 58
        System.out.println(sol.romanToInt("MCMXCIV")); // 1994
    }
}
