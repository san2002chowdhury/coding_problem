package Problems;

public class ReverseStringInArray {
    public static String[] reverse(String[] str) {
        for (int i = 0; i < str.length; i++) {
            // str[i] = new StringBuilder(str[i]).reverse().toString();
            str[i] = reverseWord(str[i]);
        }
        return str;
    }

    public static String reverseWord(String str) {
        char[] ch = str.toCharArray();
        int left = 0, right = ch.length - 1;
        while (left < right) {
            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
        }
        return new String(ch);
    }

    public static int maxSum(int[] arr) {
        int max = Integer.MIN_VALUE, currSum = 0;
        for (int i = 0; i < arr.length; i++) {
            currSum += arr[i];
            if (currSum < 0) {
                currSum = 0;
            }
            max = Math.max(max, currSum);
        }
        return max;
    }

    public static void main(String[] args) {
        // String[] str = { "Hello", "World", "Well and good" };
        // String[] ans = reverse(str);
        // for (int i = 0; i < ans.length; i++) {
        // System.out.print(ans[i] + " ");
        // }
        // int[] arr = { 34, -50, 42, 14, -5, 86 };
        // System.out.println(maxSum(arr));

    }

}
