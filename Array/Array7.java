public class Array7 {
    public static int maxSubArraySum(int[] arr) {
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j <= i; j++) {
                for (int k = i; k <= j; k++) {
                    currSum += arr[k];
                }
                System.out.println("currSum--> " + currSum);
                maxSum = maxSum < currSum ? currSum : maxSum;
            }
        }
        return maxSum;
    }

    public static void main(String args[]) {
        int[] arr = { 2, 4, 6, 8, 10 };
        System.out.println("Sum of sub_array " + maxSubArraySum(arr));
        // maxSubArraySum(arr);
    }
}
