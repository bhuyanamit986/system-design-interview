/**
 * LeetCode 4: Median of Two Sorted Arrays
 *
 * APPROACH: Binary Search on Partition
 * - Binary search on the smaller array to find the correct partition.
 * - Partition divides both arrays into left and right halves such that:
 *   max(left) <= min(right) and left has exactly (n1+n2+1)/2 elements.
 * - The median comes from the boundary elements of the partition.
 *
 * Time: O(log(min(m,n)))   Space: O(1)
 */
public class MedianOfTwoSortedArrays {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) return findMedianSortedArrays(nums2, nums1);

        int n1 = nums1.length, n2 = nums2.length;
        int lo = 0, hi = n1;
        int halfLen = (n1 + n2 + 1) / 2;

        while (lo <= hi) {
            int i = lo + (hi - lo) / 2;
            int j = halfLen - i;

            int leftMax1 = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int rightMin1 = (i == n1) ? Integer.MAX_VALUE : nums1[i];
            int leftMax2 = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int rightMin2 = (j == n2) ? Integer.MAX_VALUE : nums2[j];

            if (leftMax1 <= rightMin2 && leftMax2 <= rightMin1) {
                int leftMax = Math.max(leftMax1, leftMax2);
                if ((n1 + n2) % 2 == 1) return leftMax;
                int rightMin = Math.min(rightMin1, rightMin2);
                return (leftMax + rightMin) / 2.0;
            } else if (leftMax1 > rightMin2) {
                hi = i - 1;
            } else {
                lo = i + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted.");
    }

    public static void main(String[] args) {
        MedianOfTwoSortedArrays sol = new MedianOfTwoSortedArrays();
        System.out.println(sol.findMedianSortedArrays(new int[]{1, 3}, new int[]{2}));       // 2.0
        System.out.println(sol.findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}));    // 2.5
        System.out.println(sol.findMedianSortedArrays(new int[]{}, new int[]{1}));            // 1.0
    }
}
