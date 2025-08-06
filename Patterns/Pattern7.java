import java.util.*;

public class Pattern7 {
    public static void inverted_half_pyramid(int n) {
        int val = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(val + " ");
                val++;
            }
            val = 1;
            System.out.println();
        }
    }

    public static void main(String args[]) {
        int n = 5;
        inverted_half_pyramid(n);
    }
}
