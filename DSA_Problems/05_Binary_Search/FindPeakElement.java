/**
 * LeetCode 162: Find Peak Element
 *
 * APPROACH: Binary Search
 * - A peak element is strictly greater than its neighbors.
 * - If nums[mid] < nums[mid+1], the peak must be to the right (ascending slope).
 * - Otherwise, peak is at mid or to the left.
 * - Guaranteed to converge because nums[-1] = nums[n] = -infinity.
 *
 * Time: O(log n)   Space: O(1)
 */
public class FindPeakElement {

    public int findPeakElement(int[] nums) {
        int lo = 0, hi = nums.length - 1;

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < nums[mid + 1]) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }

        return lo;
    }

    public static void main(String[] args) {
        FindPeakElement sol = new FindPeakElement();
        System.out.println(sol.findPeakElement(new int[]{1, 2, 3, 1}));    // 2
        System.out.println(sol.findPeakElement(new int[]{1, 2, 1, 3, 5, 6, 4})); // 1 or 5
    }
}
