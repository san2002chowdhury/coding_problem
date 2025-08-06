import java.util.*;

public class Pattern5 {

    public static void hollow_rectangle(int totRows, int totCol) {
        // outer loop
        for (int i = 1; i <= totRows; i++) {
            // inner-column
            for (int j = 1; j <= totCol; j++) {
                // cell -(i,j)
                if (i == 1 || i == totRows || j == 1 || j == totCol) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        int row = 4;
        int col = 5;
        hollow_rectangle(row, col);
    }
}
