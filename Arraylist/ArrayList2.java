package Arraylist;

import java.util.ArrayList;

public class ArrayList2 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        list.add(2);
        list.add(5);
        list.add(9);
        list.add(3);
        list.add(6);
        for (int i = 0; i < list.size(); i++) {
            max = max < list.get(i) ? list.get(i) : max;
        }
        System.out.println(max);
    }
}
