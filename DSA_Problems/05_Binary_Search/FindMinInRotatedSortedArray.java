/**
 * LeetCode 153: Find Minimum in Rotated Sorted Array
 *
 * APPROACH: Binary Search
 * - Compare nums[mid] with nums[hi].
 * - If nums[mid] > nums[hi], the minimum is in the right half → lo = mid + 1.
 * - Otherwise, the minimum is at mid or in the left half → hi = mid.
 *
 * Time: O(log n)   Space: O(1)
 */
public class FindMinInRotatedSortedArray {

    public int findMin(int[] nums) {
        int lo = 0, hi = nums.length - 1;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] > nums[hi]) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return nums[lo];
    }

    public static void main(String[] args) {
        FindMinInRotatedSortedArray sol = new FindMinInRotatedSortedArray();
        System.out.println(sol.findMin(new int[]{3, 4, 5, 1, 2}));    // 1
        System.out.println(sol.findMin(new int[]{4, 5, 6, 7, 0, 1, 2})); // 0
        System.out.println(sol.findMin(new int[]{11, 13, 15, 17}));   // 11
    }
}
