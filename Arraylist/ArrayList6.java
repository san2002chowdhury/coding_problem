package Arraylist;

import java.util.ArrayList;

public class ArrayList6 {
    public static int[] PairSum(ArrayList<Integer> list, int target) {
        // int start = 0, end = 0;
        // for (int i = 0; i < list.size(); i++) {
        // for (int j = i + 1; j < list.size(); j++) {
        // if (list.get(j - 1) + list.get(j) == target) {
        // System.out.println((list.get(j - 1) + list.get(j)));
        // start = j - 1;
        // end = j;
        // }
        // }
        // }
        // for (int i = 1; i < list.size(); i++) {
        // if (list.get(i - 1) + list.get(i) == target) {
        // start = i - 1;
        // end = i;
        // }
        // }
        int start = 0, end = list.size() - 1;
        while (start < end) {
            if (list.get(start) + list.get(end) == target) {
                return new int[] { start, end };
            } else if (list.get(start) + list.get(end) < target) {
                start++;

            } else {
                end--;
            }
        }
        return new int[] { start, end };
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int target = 11;
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        int[] ans = PairSum(list, target);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i] + " ");
        }
        // System.out.println(PairSum(list, target));
    }
}
