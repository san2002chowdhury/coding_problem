package Hash;

import java.util.*;

public class Hash1 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        // Insert
        map.put("India", 10);
        map.put("Japan", 9);
        map.put("Nepal", 8);
        map.put("Bhutan", 5);
        System.out.println(map);
        // Get
        System.out.println(map.get("Japan"));
        // System.out.println(map.get("Japan8"));
        // Contain
        System.out.println(map.containsKey("India"));
        // System.out.println(map.containsKey("India5"));
        map.remove("Japan");
        System.out.println(map);
        System.out.println(map.size());
        map.clear();
        System.out.println(map);

    }
}