package Arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class Arraylist1 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        // // list.remove(2);
        // list.set(2, 3);
        // System.out.println(list.contains(5));

        // System.out.println(list.size());
        Collections.sort(list, Collections.reverseOrder());
        System.out.println(list);
    }
}
