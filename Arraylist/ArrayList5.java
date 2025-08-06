package Arraylist;

public class ArrayList5 {
    public static int Mostwater(int[] arr) {
        int water = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int height = Math.min(arr[i], arr[j]);
                int currWater = height * (j - i);
                water = Math.max(water, currWater);
            }

        }
        return water;
    }

    public static int TwoPointerApproach(int[] arr) {
        int water = 0;
        int lp = 0, rp = arr.length - 1;
        while (lp < rp) {
            int height = Math.min(arr[lp], arr[rp]);
            int currWater = height * Math.abs(rp - lp);
            water = Math.max(water, currWater);
            if (arr[lp] < arr[rp]) {
                lp++;
            } else {
                rp--;
            }
        }
        return water;
    }

    public static void main(String[] args) {
        // container with max water
        int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };
        // System.out.println("We can store--> " + Mostwater(height));
        System.out.println("We can store--> " + TwoPointerApproach(height));

    }
}
