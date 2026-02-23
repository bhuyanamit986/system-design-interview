import java.util.*;

/**
 * LeetCode 632: Smallest Range Covering Elements from K Lists
 *
 * APPROACH: Min-Heap tracking current pointers across K lists
 * - Initialize heap with the first element of each list. Track global max.
 * - Pop the minimum. The current range is [min, max].
 * - Advance the pointer of the list that had the min, push the next element.
 * - Update max. Stop when any list is exhausted.
 *
 * Time: O(n * k * log k)  where n = max list length
 * Space: O(k)
 */
public class SmallestRangeCoveringKLists {

    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int currentMax = Integer.MIN_VALUE;

        for (int i = 0; i < nums.size(); i++) {
            int val = nums.get(i).get(0);
            minHeap.offer(new int[]{val, i, 0}); // value, list index, element index
            currentMax = Math.max(currentMax, val);
        }

        int[] bestRange = {minHeap.peek()[0], currentMax};

        while (true) {
            int[] min = minHeap.poll();
            int listIdx = min[1], elemIdx = min[2];

            if (currentMax - min[0] < bestRange[1] - bestRange[0]) {
                bestRange[0] = min[0];
                bestRange[1] = currentMax;
            }

            if (elemIdx + 1 == nums.get(listIdx).size()) break;

            int nextVal = nums.get(listIdx).get(elemIdx + 1);
            currentMax = Math.max(currentMax, nextVal);
            minHeap.offer(new int[]{nextVal, listIdx, elemIdx + 1});
        }

        return bestRange;
    }

    public static void main(String[] args) {
        SmallestRangeCoveringKLists sol = new SmallestRangeCoveringKLists();
        List<List<Integer>> nums = Arrays.asList(
            Arrays.asList(4, 10, 15, 24, 26),
            Arrays.asList(0, 9, 12, 20),
            Arrays.asList(5, 18, 22, 30)
        );
        System.out.println(Arrays.toString(sol.smallestRange(nums))); // [20, 24]
    }
}
