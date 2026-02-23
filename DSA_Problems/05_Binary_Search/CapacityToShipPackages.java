/**
 * LeetCode 1011: Capacity To Ship Packages Within D Days
 *
 * APPROACH: Binary Search on Answer
 * - Search space: [max(weights), sum(weights)]
 *   - Minimum capacity = heaviest single package.
 *   - Maximum capacity = ship everything in 1 day.
 * - For a given capacity, greedily check if we can ship within d days.
 * - Binary search for the minimum valid capacity.
 *
 * Time: O(n * log(sum - max))   Space: O(1)
 */
public class CapacityToShipPackages {

    public int shipWithinDays(int[] weights, int days) {
        int lo = 0, hi = 0;
        for (int w : weights) {
            lo = Math.max(lo, w);
            hi += w;
        }

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canShip(weights, days, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    private boolean canShip(int[] weights, int days, int capacity) {
        int daysNeeded = 1, currentLoad = 0;
        for (int w : weights) {
            if (currentLoad + w > capacity) {
                daysNeeded++;
                currentLoad = 0;
            }
            currentLoad += w;
        }
        return daysNeeded <= days;
    }

    public static void main(String[] args) {
        CapacityToShipPackages sol = new CapacityToShipPackages();
        System.out.println(sol.shipWithinDays(new int[]{1,2,3,4,5,6,7,8,9,10}, 5)); // 15
        System.out.println(sol.shipWithinDays(new int[]{3,2,2,4,1,4}, 3));           // 6
        System.out.println(sol.shipWithinDays(new int[]{1,2,3,1,1}, 4));             // 3
    }
}
