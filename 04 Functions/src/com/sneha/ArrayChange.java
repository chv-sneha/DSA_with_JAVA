package com.sneha;
import java.util.Arrays;

public class ArrayChange {
    public static void main(String[] args) {
        // create an array
        int arr[] = {1, 2, 43, 56, 89};
        changeArr(arr);
        System.out.println(Arrays.toString(arr));
    }

    private static void changeArr(int[] nums) {
        nums[0] = 78;
        // now the 0th index should be 78 instead of 1
    }
}
