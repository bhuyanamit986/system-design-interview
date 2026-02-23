/**
 * LeetCode 1482: Minimum Number of Days to Make m Bouquets
 *
 * APPROACH: Binary Search on Answer (number of days)
 * - Search space: [min(bloomDay), max(bloomDay)]
 * - For a given day, check how many bouquets we can make: iterate through flowers,
 *   count consecutive bloomed flowers, form a bouquet when count reaches k.
 * - Binary search for the minimum day where we can form >= m bouquets.
 *
 * Time: O(n * log(max - min))   Space: O(1)
 */
public class MinDaysToMakeBouquets {

    public int minDays(int[] bloomDay, int m, int k) {
        if ((long) m * k > bloomDay.length) return -1;

        int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
        for (int d : bloomDay) {
            lo = Math.min(lo, d);
            hi = Math.max(hi, d);
        }

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canMake(bloomDay, m, k, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    private boolean canMake(int[] bloomDay, int m, int k, int day) {
        int bouquets = 0, consecutive = 0;
        for (int d : bloomDay) {
            if (d <= day) {
                consecutive++;
                if (consecutive == k) {
                    bouquets++;
                    consecutive = 0;
                }
            } else {
                consecutive = 0;
            }
        }
        return bouquets >= m;
    }

    public static void main(String[] args) {
        MinDaysToMakeBouquets sol = new MinDaysToMakeBouquets();
        System.out.println(sol.minDays(new int[]{1,10,3,10,2}, 3, 1));     // 3
        System.out.println(sol.minDays(new int[]{1,10,3,10,2}, 3, 2));     // -1
        System.out.println(sol.minDays(new int[]{7,7,7,7,12,7,7}, 2, 3)); // 12
    }
}
