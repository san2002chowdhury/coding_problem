import java.util.*;;

public class Array2 {
    public static int Largest(int arr[]) {
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > ans) {
                ans = arr[i];
            }

        }
        return ans;
    }

    public static void main(String args[]) {
        // int[] number = { 1, 2, 99, 3, 100 };
        int[] number = { 1, 1, 1, 1, 1 };

        System.out.println("Largest Number--> " + Largest(number));
    }
}
