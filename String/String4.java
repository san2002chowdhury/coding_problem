public class String4 {
    public static String upperCase(String str) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (i == 0) {
                ans.append(Character.toUpperCase(ch));
            } else if (ch == ' ' && i < str.length() - 1) {
                ans.append(ch);
                i++;
                ans.append(Character.toUpperCase(str.charAt(i)));
            } else {
                ans.append(ch);
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        String str = "hi, i am santanu";
        System.out.println("Ans--> " + upperCase(str));
    }
}
