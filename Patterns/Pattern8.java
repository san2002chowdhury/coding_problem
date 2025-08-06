import java.util.*;

public class Pattern8 {
    public static void floydTriangle(int n) {
        int val = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(val + " ");
                val++;
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        int n = 5;
        floydTriangle(n);
    }
}
