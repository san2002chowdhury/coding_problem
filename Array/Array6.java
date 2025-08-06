public class Array6 {
    public static void Subarrays(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j <= i; j++) {
                for (int k = i; k <= j; k++) {
                    System.out.print(arr[k] + " ");// sub Array
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        int[] arr = { 2, 4, 6, 8, 10 };
        Subarrays(arr);
    }
}