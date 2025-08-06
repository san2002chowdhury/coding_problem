public class Array11 {
    public static int buyAndsellStock(int arr[]) {
        int maxProfit = 0;
        int buyPrice = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (buyPrice < arr[i]) {// profit
                int profit = arr[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            } else {
                buyPrice = arr[i];
            }
        }
        return maxProfit;
    }

    public static void main(String args[]) {
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        System.out.println("profit--> " + buyAndsellStock(prices));
    }
}
