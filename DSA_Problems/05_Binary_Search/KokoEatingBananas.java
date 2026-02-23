/**
 * LeetCode 875: Koko Eating Bananas
 *
 * APPROACH: Binary Search on Answer
 * - Search space: [1, max(piles)]
 * - For a given speed k, calculate total hours = sum(ceil(pile/k)) for each pile.
 * - Binary search for the minimum k where total hours <= h.
 *
 * Time: O(n * log(max))   Space: O(1)
 */
public class KokoEatingBananas {

    public int minEatingSpeed(int[] piles, int h) {
        int lo = 1, hi = 0;
        for (int p : piles) hi = Math.max(hi, p);

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canFinish(piles, h, mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return lo;
    }

    private boolean canFinish(int[] piles, int h, int speed) {
        long hours = 0;
        for (int p : piles) {
            hours += (p + speed - 1) / speed; // ceil division
        }
        return hours <= h;
    }

    public static void main(String[] args) {
        KokoEatingBananas sol = new KokoEatingBananas();
        System.out.println(sol.minEatingSpeed(new int[]{3, 6, 7, 11}, 8));      // 4
        System.out.println(sol.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5)); // 30
        System.out.println(sol.minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6)); // 23
    }
}
