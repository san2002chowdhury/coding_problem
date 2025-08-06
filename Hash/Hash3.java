package Hash;

import java.util.ArrayList;
import java.util.HashMap;

public class Hash3 {
    public static ArrayList<Integer> MajorityElement(int[] arr, int target) {
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }
        System.out.println(list);
        for (Integer i : map.keySet()) {
            if (map.get(i) > target) {
                list.add(i);
            }
        }
        return list;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 3, 2, 5, 1, 3, 1, 5, 1 };
        int target = arr.length / 4;
        ArrayList<Integer> list = MajorityElement(arr, target);
        for (Integer el : list) {
            System.out.print("ans-> " + el);
        }
    }
}
