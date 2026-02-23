/**
 * LeetCode 33: Search in Rotated Sorted Array
 *
 * APPROACH: Modified Binary Search
 * - At least one half [lo..mid] or [mid..hi] is sorted.
 * - Determine which half is sorted by comparing nums[lo] vs nums[mid].
 * - Check if target lies in the sorted half; if yes, search there, otherwise search the other half.
 *
 * Time: O(log n)   Space: O(1)
 */
public class SearchInRotatedSortedArray {

    public int search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] == target) return mid;

            if (nums[lo] <= nums[mid]) {
                // left half is sorted
                if (target >= nums[lo] && target < nums[mid]) {
                    hi = mid - 1;
                } else {
                    lo = mid + 1;
                }
            } else {
                // right half is sorted
                if (target > nums[mid] && target <= nums[hi]) {
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        SearchInRotatedSortedArray sol = new SearchInRotatedSortedArray();
        System.out.println(sol.search(new int[]{4,5,6,7,0,1,2}, 0)); // 4
        System.out.println(sol.search(new int[]{4,5,6,7,0,1,2}, 3)); // -1
        System.out.println(sol.search(new int[]{1}, 0));              // -1
    }
}
