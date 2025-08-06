package Problems;

import java.util.*;
import java.util.HashMap;

public class RemoveDuplicate {
    public static int remove(int[] arr) {
        int count = 1;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] != arr[i - 1]) {
                count++;
            }
        }
        return count;
    }

    public static int removeHash(int[] arr) {
        int count = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        for (Integer el : map.keySet()) {
            count++;
        }
        return count;
    }

    // optimal apporach
    public static int removeOptimal(int[] arr) {
        int i = 0, j = 1;
        for (; j < arr.length; j++) {
            if (arr[i] < arr[j]) {
                int temp = arr[i + 1];
                arr[i + 1] = arr[j];
                arr[j] = temp;
                i++;
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        int[] nums = { 0, 1, 1, 1, 2, 2, 3, 6, 9 };
        // System.out.println(remove(nums));
        // System.out.println(removeHash(nums));
        System.out.println(removeOptimal(nums));
    }
}
