public class String3 {
    public static String SubString(String str, int s, int e) {
        String subStr = "";
        for (int i = s; i < e; i++) {
            subStr += str.charAt(i);
        }
        return subStr;
    }

    public static void main(String[] args) {
        String str = "HelloWorld";
        System.out.println(SubString(str, 0, str.length()));
    }
}
