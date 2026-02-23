/**
 * LeetCode 1497: Check If Array Pairs Are Divisible by k
 *
 * APPROACH: Remainder Frequency Matching
 * - Count frequency of each remainder (num % k). Handle negatives: ((num % k) + k) % k.
 * - remainder 0 must have even count (pairs among themselves).
 * - For remainder r and (k - r), frequencies must match.
 * - If k is even, remainder k/2 must also have even count.
 *
 * Time: O(n)   Space: O(k)
 */
public class CheckArrayPairsDivisibleByK {

    public boolean canArrange(int[] arr, int k) {
        int[] remainderCount = new int[k];

        for (int num : arr) {
            int rem = ((num % k) + k) % k;
            remainderCount[rem]++;
        }

        if (remainderCount[0] % 2 != 0) return false;

        for (int r = 1; r <= k / 2; r++) {
            if (r == k - r) {
                if (remainderCount[r] % 2 != 0) return false;
            } else {
                if (remainderCount[r] != remainderCount[k - r]) return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        CheckArrayPairsDivisibleByK sol = new CheckArrayPairsDivisibleByK();
        System.out.println(sol.canArrange(new int[]{1, 2, 3, 4, 5, 10, 6, 7, 8, 9}, 5)); // true
        System.out.println(sol.canArrange(new int[]{1, 2, 3, 4, 5, 6}, 7));                // true
        System.out.println(sol.canArrange(new int[]{1, 2, 3, 4, 5, 6}, 10));               // false
        System.out.println(sol.canArrange(new int[]{-1, 1, -2, 2, -3, 3, -4, 4}, 3));      // true
    }
}
