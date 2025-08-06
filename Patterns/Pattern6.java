import java.util.*;

public class Pattern6 {
    public static void inverted_Pyramid(int n) {
        for (int line = 1; line <= n; line++) {
            for (int star = 1; star <= n - line; star++) {
                System.out.print(" ");
            }
            for (int star = 1; star <= line; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        int n = 4;
        inverted_Pyramid(n);
    }
}
