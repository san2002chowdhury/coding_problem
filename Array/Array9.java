public class Array9 {
    public static int kAlgo(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        for (int i = 0; i < arr.length; i++) {
            currSum = currSum + arr[i];
            if (currSum < 0) {
                currSum = 0;
            }
            maxSum = Math.max(currSum, maxSum);
        }
        return maxSum;
    }

    public static int kNegAlgo(int[] arr) {
        int currSum = 0;
        int maxSum = 0;
        int flag = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                flag = 1;
            } else {
                flag = 0;
            }
        }
        if (flag == 0) {
            for (int i = 0; i < arr.length; i++) {
                currSum = arr[i];
                maxSum = Math.min(currSum, maxSum);
            }
        }
        return maxSum;
    }

    public static void main(String args[]) {
        // int[] arr = { -2, -3, 4, -1, -2, 1, 5, -3 };
        // System.out.println("Max Sum-> " + kAlgo(arr));
        int[] arr = { -1, -2, -3, -4 };
        System.out.println("Max Sum-> " + kNegAlgo(arr));

    }
}
