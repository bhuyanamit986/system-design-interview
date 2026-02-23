/**
 * LeetCode 540: Single Element in a Sorted Array
 *
 * APPROACH: Binary Search on Pair Index Pattern
 * - Every element appears exactly twice except one.
 * - Before the single element: pairs start at even indices (nums[0]==nums[1], nums[2]==nums[3]...).
 * - After the single element: pairs shift (start at odd indices).
 * - Binary search: check if mid is part of a correct pair to determine which side the single element is on.
 *
 * Time: O(log n)   Space: O(1)
 */
public class SingleElementInSortedArray {

    public int singleNonDuplicate(int[] nums) {
        int lo = 0, hi = nums.length - 1;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (mid % 2 == 1) mid--;

            if (nums[mid] == nums[mid + 1]) {
                lo = mid + 2;
            } else {
                hi = mid;
            }
        }

        return nums[lo];
    }

    public static void main(String[] args) {
        SingleElementInSortedArray sol = new SingleElementInSortedArray();
        System.out.println(sol.singleNonDuplicate(new int[]{1,1,2,3,3,4,4,8,8})); // 2
        System.out.println(sol.singleNonDuplicate(new int[]{3,3,7,7,10,11,11}));   // 10
    }
}
