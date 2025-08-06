package Problems;

import java.util.ArrayList;
import java.util.Arrays;

public class MissingNumber {
    public static int missing(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] + 1 != arr[i + 1]) {
                return arr[i] + 1;
            }
        }
        return 0;
    }

    public static ArrayList<Integer> missingListWay(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] + 1 != arr[i + 1]) {
                list.add((arr[i] + 1));
            }

        }
        return list;

    }

    public static int xorApproch(int[] arr) {
        int ans = arr.length;
        for (int i = 0; i < arr.length; i++) {
            ans = ans ^ i;
            ans = ans ^ arr[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 3, 0, 1 };
        // Arrays.sort(arr);
        // int ans = missing(arr);
        System.out.println(xorApproch(arr));
        // System.out.println(missingListWay(arr));
    }

}
