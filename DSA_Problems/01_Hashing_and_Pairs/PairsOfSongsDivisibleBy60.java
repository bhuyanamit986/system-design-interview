/**
 * LeetCode 1010: Pairs of Songs With Total Durations Divisible by 60
 *
 * APPROACH: Remainder Frequency Trick
 * - For each song duration, compute remainder = time[i] % 60
 * - We need pairs where (r1 + r2) % 60 == 0
 * - That means complement = (60 - remainder) % 60
 * - Use a frequency array of size 60 to count remainders seen so far
 *
 * Time: O(n)   Space: O(1) — fixed array of size 60
 */
public class PairsOfSongsDivisibleBy60 {

    public int numPairsDivisibleBy60(int[] time) {
        int[] remainderCount = new int[60];
        int pairs = 0;

        for (int t : time) {
            int remainder = t % 60;
            int complement = (60 - remainder) % 60;
            pairs += remainderCount[complement];
            remainderCount[remainder]++;
        }

        return pairs;
    }

    public static void main(String[] args) {
        PairsOfSongsDivisibleBy60 sol = new PairsOfSongsDivisibleBy60();
        System.out.println(sol.numPairsDivisibleBy60(new int[]{30, 20, 150, 100, 40})); // 3
        System.out.println(sol.numPairsDivisibleBy60(new int[]{60, 60, 60}));            // 3
    }
}
