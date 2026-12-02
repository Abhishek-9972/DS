package DS.Array.ArrayManipulation.a01MergeSortedArray;

// Java program to merge two sorted arrays/

/**
 * Time
 * O(n + m)
 * Space
 * O(n + m)
 */
public class MergeSorted {
    // Driver code
    public static void main(String[] args) {
        int arr1[] = {1, 3, 5, 7};
        int n1 = arr1.length;

        int arr2[] = {2, 4, 6, 8};
        int n2 = arr2.length;

        MergeSorted mergeSorted = new MergeSorted();
        mergeSorted.merge(arr1, n1, arr2, n2);
    }

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }

        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
    }
}
