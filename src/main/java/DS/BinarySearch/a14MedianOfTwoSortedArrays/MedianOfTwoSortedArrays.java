package DS.BinarySearch.a14MedianOfTwoSortedArrays;

public class MedianOfTwoSortedArrays {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);   // binary search the shorter array
        }
        int m = nums1.length, n = nums2.length;
        int half = (m + n + 1) / 2;                        // size of the left side
        int lo = 0, hi = m;

        while (lo <= hi) {
            int i = (lo + hi) / 2;     // how many we take from nums1
            int j = half - i;          // the rest come from nums2

            int aLeft = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int aRight = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int bLeft = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int bRight = (j == n) ? Integer.MAX_VALUE : nums2[j];

            if (aLeft <= bRight && bLeft <= aRight) {      // correct cut
                if ((m + n) % 2 == 1) {
                    return Math.max(aLeft, bLeft);
                }
                return (Math.max(aLeft, bLeft) + Math.min(aRight, bRight)) / 2.0;
            } else if (aLeft > bRight) {
                hi = i - 1;            // took too many from nums1
            } else {
                lo = i + 1;            // took too few from nums1
            }
        }
        throw new IllegalArgumentException("Input arrays are not sorted");
    }
}
