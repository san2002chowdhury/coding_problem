package Hash;

import java.util.HashSet;

public class Hash2 {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("Ema");
        set.add("Uma");
        set.add("Lma");
        set.add("Ema");
        set.add("Lma");
        set.add("Uma");
        set.add("Uma");
        System.out.println(set);
        System.out.println(set.size());
        for (String el : set) {
            System.out.println("Value-> " + el);
        }

    }
}
