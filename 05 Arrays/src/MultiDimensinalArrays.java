import java.util.Arrays;
import java.util.Scanner;

public class MultiDimensinalArrays {
    public static void main(String[] args) {

        // A multidimensional array
        /*
             1 2 3
             4 5 6
             7 8 9
         */
        Scanner sc = new Scanner(System.in);

        int [][] arr = new int[3][3];
        // length of an multi dimensional Array = size of rows
        // declaring column size is not compulsary
        System.out.println(arr.length);

        // taking an input in multi Dimensional Arrays
        for(int row = 0 ; row < arr.length ; row++){
            // for each column in every row
            for(int col = 0 ; col < arr[row].length ; col++){
                arr[row][col] = sc.nextInt();
            }
        }

        // output -> method 1
        for(int row = 0 ; row < arr.length ; row++){
            // for each column in every row
            for(int col = 0 ; col < arr[row].length ; col++){
                System.out.print(arr[row][col] + " ");
            }
        }

        // output -> method 02
        for(int row = 0 ; row < arr.length ; row++){
            System.out.println(Arrays.toString(arr[row]));
        }

        // output -> method 03
        for(int[] a : arr){
            System.out.println(Arrays.toString(a));
        }
    }
}
