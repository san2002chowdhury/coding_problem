package Arraylist;

import java.util.ArrayList;

public class ArrayList7 {
    public static int[] RotatedPairSum(int[] arr, int target) {
        int start = 0, end = 0;
        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            if (arr[j - 1] > arr[j]) {
                i = j;
                break;
            }

        }
        int lp = i, rp = i - 1, n = arr.length;
        while (lp != rp) {
            int sum = arr[lp] + arr[rp];
            if (sum == target) {
                return new int[] { lp, rp };
            }
            if (sum < target) {
                lp = (lp + 1) % n;
            } else {
                rp = (n + rp - 1) % n;
            }

        }
        return new int[] { start, end };
    }

    public static void main(String[] args) {
        int[] list = { 11, 15, 6, 8, 9, 10 };
        int target = 16;
        int[] ans = RotatedPairSum(list, target);
        for (int val : ans) {
            System.out.print(val + " ");
        }
    }
}
