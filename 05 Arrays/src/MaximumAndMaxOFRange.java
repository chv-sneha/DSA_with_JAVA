import java.util.*;

public class MaximumAndMaxOFRange {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 99};
        System.out.println(maxRange(arr, 1, 4));
        System.out.println(maximum(arr));
    }

    // method for  maximum in a range
    static int maxRange(int[] arr, int start, int end){
        // Edge cases
        if(arr == null){
            return -1;
        }

        if(start > end){
            return -1;
        }

        int maxVal = arr[0];
        for(int i = start ; i <= end ; i++){
            if(arr[i] > maxVal){
                maxVal = arr[i];
            }
        }
        return maxVal;
    }

    // maximum number in an array
    public static int maximum(int[] arr){
        // Edge cases
        if(arr.length == 0){
            return -1;
        }
        int maxVal = arr[0];
        for(int i =1 ; i < arr.length ; i++){
            if(arr[i] > maxVal){
                maxVal = arr[i];
            }
        }
        return maxVal;
    }
}
