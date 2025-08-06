public class Array8 {
    public static int PrefixSum(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {
                currSum = i == 0 ? prefix[j] : prefix[j] - prefix[i - 1];
                maxSum = maxSum < currSum ? currSum : maxSum;
            }
        }
        return maxSum;
    }

    public static void main(String args[]) {
        int[] arr = { 2, 4, 6, 8, 10 };
        System.out.println("Max SubArray Sum " + PrefixSum(arr));
    }
}
