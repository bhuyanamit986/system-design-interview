import java.util.Arrays;

/**
 * Aggressive Cows (SPOJ / Binary Search Classic)
 *
 * APPROACH: Binary Search on Answer (minimum distance)
 * - Sort stall positions.
 * - Search space: [1, max_pos - min_pos]
 * - For a given minimum distance d, greedily place cows:
 *   place first cow at first stall, then place each subsequent cow at the next
 *   stall that is >= d away from the last placed cow.
 * - Binary search for the maximum feasible minimum distance.
 *
 * Time: O(n log n + n log(range))   Space: O(1)
 */
public class AggressiveCows {

    public int maxMinDistance(int[] stalls, int cows) {
        Arrays.sort(stalls);
        int lo = 1, hi = stalls[stalls.length - 1] - stalls[0];

        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (canPlace(stalls, cows, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }

        return lo;
    }

    private boolean canPlace(int[] stalls, int cows, int minDist) {
        int placed = 1, lastPos = stalls[0];
        for (int i = 1; i < stalls.length; i++) {
            if (stalls[i] - lastPos >= minDist) {
                placed++;
                lastPos = stalls[i];
                if (placed == cows) return true;
            }
        }
        return placed >= cows;
    }

    public static void main(String[] args) {
        AggressiveCows sol = new AggressiveCows();
        System.out.println(sol.maxMinDistance(new int[]{1, 2, 8, 4, 9}, 3)); // 3
        System.out.println(sol.maxMinDistance(new int[]{1, 2, 4, 8, 9}, 3)); // 3
    }
}
