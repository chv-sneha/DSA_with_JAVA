import java.util.Arrays;

public class SerachIn2DArray {
    public static void main(String[] args) {
        // A 2D Array declared and initialized
        int[][] arr = {
                {1, 2, 3},
                {23, 56, 11, 12},
                {3, 67, 89, 34, 12, 11}
        };
        int target = 90;
        // I want to return the row and column in which the lement is present
        // In the form { row, col }
        // Declare an array ( 1D array ) to store that row and col
        int[] ans = search(arr, target);
        // outputs : [-1, -1]
        System.out.println(Arrays.toString(ans));
        System.out.println(max(arr));

        // just to check what MIN_VALUE contains
        System.out.println(Integer.MIN_VALUE);
    }

    // 2D Array is an array of array
    static int[] search(int[][] arr, int target){
        for(int row = 0 ;  row < arr.length ; row++){
            for(int col = 0 ; col < arr[row].length ; col++){
                if(arr[row][col] == target){
                    return new int[]{row,col};
                }
            }
        }
//        return null;
        return new int[]{-1,-1};
    }

    // finding the max value
    static int max(int[][] arr){
        int max = Integer.MIN_VALUE;
        // Handle compatibility
        // check array in array hence int[]
        for(int[] row : arr){
            // checking element in an row , hence int elem
            for(int elem : row){
                if( elem > max ){
                    max = elem;
                }
            }
        }
        return max;
    }
}
