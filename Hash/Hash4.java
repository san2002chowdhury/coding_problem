package Hash;

import java.util.HashMap;

public class Hash4 {
    public static Boolean ValidAanagram(String str1, String str2) {
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        if (str1.length() != str2.length()) {
            return false;
        } else {
            for (int i = 0; i < str1.length(); i++) {
                map1.put(str1.charAt(i), map1.getOrDefault(str1.charAt(i), 0) + 1);
            }
            for (int i = 0; i < str2.length(); i++) {
                map2.put(str2.charAt(i), map2.getOrDefault(str2.charAt(i), 0) + 1);
            }
            for (Character ch : map1.keySet()) {
                if (map1.get(ch) != map2.get(ch)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String str1 = "Keen2", str2 = "Knee1";
        System.out.println(ValidAanagram(str1, str2));
    }
}
