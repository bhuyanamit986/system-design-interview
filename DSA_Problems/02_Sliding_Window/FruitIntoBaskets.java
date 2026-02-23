import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 904: Fruit Into Baskets
 *
 * APPROACH: Sliding Window with At Most 2 Distinct Types
 * - Longest subarray with at most 2 distinct values.
 * - Expand window, track frequency of each fruit type.
 * - When more than 2 types, shrink from left.
 *
 * Time: O(n)   Space: O(1) — at most 3 entries in map
 */
public class FruitIntoBaskets {

    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> basket = new HashMap<>();
        int left = 0, maxFruits = 0;

        for (int right = 0; right < fruits.length; right++) {
            basket.merge(fruits[right], 1, Integer::sum);

            while (basket.size() > 2) {
                int leftFruit = fruits[left];
                basket.merge(leftFruit, -1, Integer::sum);
                if (basket.get(leftFruit) == 0) basket.remove(leftFruit);
                left++;
            }

            maxFruits = Math.max(maxFruits, right - left + 1);
        }

        return maxFruits;
    }

    public static void main(String[] args) {
        FruitIntoBaskets sol = new FruitIntoBaskets();
        System.out.println(sol.totalFruit(new int[]{1, 2, 1}));       // 3
        System.out.println(sol.totalFruit(new int[]{0, 1, 2, 2}));    // 3
        System.out.println(sol.totalFruit(new int[]{1, 2, 3, 2, 2})); // 4
    }
}
