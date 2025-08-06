public class Pattern13 {
    public static void Diamond(int n) {
        for (int i = 1; i <= n + 1 / 2; i++) {
            for (int j = 1; j <= (n - +1 / 2) - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i * 2 - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n + 1 / 2; i >= 1; i--) {
            for (int j = 1; j <= (n - +1 / 2) - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i * 2 - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        int n = 4;
        Diamond(n);
    }

}
