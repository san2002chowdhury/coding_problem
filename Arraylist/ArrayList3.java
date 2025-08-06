package Arraylist;

import java.util.ArrayList;

public class ArrayList3 {
    public static ArrayList<Integer> swap(ArrayList<Integer> list, int idx1, int idx2) {
        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
        return list;
    }

    public static int maxSubArraySum(ArrayList<Integer> list) {
        int max = Integer.MIN_VALUE;
        int cs = 0;
        for (int i = 0; i < list.size(); i++) {
            cs += list.get(i);
            if (cs < 0) {
                cs = 0;
            }
            max = Math.max(max, cs);

        }
        return max;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        // System.out.println(list);
        // int idx1 = 1, idx2 = 3;
        // System.out.println(swap(list, idx1, idx2));
        System.out.println("max-> " + maxSubArraySum(list));

    }
}
