import java.util.*;

public class Array1 {
    public static int LinearSearch(int arr[], int key) {
        int ans = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                ans = i;
            }
        }
        return ans;
    }

    public static void main(String args[]) {
        int marks[] = { 2, 4, 6, 8, 10, 12, 14, 16 };
        int key = 10;
        System.out.println("ans--> " + LinearSearch(marks, key));
    }
}