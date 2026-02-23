import java.util.HashMap;
import java.util.Map;

/**
 * Count Pairs with Given XOR
 *
 * APPROACH: HashMap Frequency
 * - For each element a, if a XOR b = k, then b = a XOR k.
 * - Check how many times (a XOR k) has appeared so far.
 *
 * Time: O(n)   Space: O(n)
 */
public class CountPairsWithGivenXOR {

    public int countPairs(int[] arr, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int count = 0;

        for (int num : arr) {
            int complement = num ^ k;
            count += freq.getOrDefault(complement, 0);
            freq.merge(num, 1, Integer::sum);
        }

        return count;
    }

    public static void main(String[] args) {
        CountPairsWithGivenXOR sol = new CountPairsWithGivenXOR();
        System.out.println(sol.countPairs(new int[]{5, 4, 10, 15, 7, 6}, 5)); // 1 (10^15=5)
        System.out.println(sol.countPairs(new int[]{3, 6, 8, 10, 15, 50}, 5)); // 2
    }
}
