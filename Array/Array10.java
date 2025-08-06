import java.util.*;

public class Array10 {
    public static int TrappedRainwater(int arr[]) {
        int[] leftMax = new int[arr.length];
        int[] rightMax = new int[arr.length];
        leftMax[0] = arr[0];
        rightMax[arr.length - 1] = arr[arr.length - 1];
        // Calculate left max boundary
        for (int i = 1; i < arr.length; i++) {
            leftMax[i] = Math.max(arr[i], leftMax[i - 1]);
        }
        // Calculate right max boundary
        for (int i = arr.length - 2; i >= 0; i--) {
            rightMax[i] = Math.max(arr[i], rightMax[i + 1]);
        }
        System.out.println("left Max " + leftMax[0]);
        System.out.println("left Max " + rightMax[0]);
        // loop
        // waterlevel=min(leftmax bound,rightmax bound)
        int trappedRainwater = 0;
        for (int i = 0; i < arr.length; i++) {
            int waterlevel = Math.min(leftMax[i], rightMax[i]);
            trappedRainwater += waterlevel - arr[i];
        }
        return trappedRainwater;

    }

    public static void main(String args[]) {
        int[] height = { 4, 2, 0, 6, 3, 2, 5 };
        System.out.println("Trapped rain water " + TrappedRainwater(height));
    }
}
