/**
 * LeetCode 165: Compare Version Numbers
 *
 * APPROACH: Two-pointer Parsing
 * - Split by '.' or parse segment by segment using two pointers.
 * - Compare each revision number. If one version has fewer segments, treat missing as 0.
 *
 * Time: O(max(m, n))   Space: O(1) with two-pointer approach
 */
public class CompareVersionNumbers {

    public int compareVersion(String version1, String version2) {
        int i = 0, j = 0;
        int n1 = version1.length(), n2 = version2.length();

        while (i < n1 || j < n2) {
            int v1 = 0, v2 = 0;

            while (i < n1 && version1.charAt(i) != '.') {
                v1 = v1 * 10 + (version1.charAt(i) - '0');
                i++;
            }

            while (j < n2 && version2.charAt(j) != '.') {
                v2 = v2 * 10 + (version2.charAt(j) - '0');
                j++;
            }

            if (v1 < v2) return -1;
            if (v1 > v2) return 1;

            i++; j++;
        }

        return 0;
    }

    public static void main(String[] args) {
        CompareVersionNumbers sol = new CompareVersionNumbers();
        System.out.println(sol.compareVersion("1.01", "1.001"));    // 0
        System.out.println(sol.compareVersion("1.0", "1.0.0"));    // 0
        System.out.println(sol.compareVersion("0.1", "1.1"));      // -1
        System.out.println(sol.compareVersion("1.0.1", "1"));      // 1
    }
}
