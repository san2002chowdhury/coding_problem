package Problems;

import java.util.Arrays;

public class MergeTwoSortedArray {
    public static int[] merge(int[] arr1, int[] arr2, int m, int n) {
        // int index = m;
        for (int i = 0; i < n; i++) {
            // arr1[index] = arr2[i];
            // index++;
            arr1[m++] = arr2[i];

        }
        Arrays.sort(arr1);
        return arr1;
    }

    public static int[] optimal(int[] arr1, int[] arr2, int m, int n) {
        int i = m - 1, j = n - 1, x = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (arr1[i] > arr2[j]) {
                arr1[x] = arr1[i];
                i--;
                x--;
            }
            if (arr2[j] > arr1[i]) {
                arr1[x] = arr2[j];
                j--;
                x--;
            } else {
                arr1[x] = arr1[i];
                x--;
                i--;
            }
        }
        return arr1;
    }

    public static void main(String[] args) {
        int[] nums1 = { 1, 2, 3, 0, 0, 0 };
        int[] nums2 = { 2, 5, 6 };
        // int[] arr = merge(nums1, nums2, 3, 3);
        int arr[] = optimal(nums1, nums2, 3, 3);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
