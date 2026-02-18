/* staircase approach
Time compelxity is : O ( n + m )
if the element is greater than target then move left
if the element is less than target then move down
arr = { 1,2,3
        4,5,6
        7,8,9 }
no of rows : arr.length
no of cols : arr[0].length

the matrix is row-wise sorted : row is increasing
the matrix is column-wise sorted : column is increasing
 */

import java.util.Arrays;

class Sorted2DArray{
    public static void main(String args[]){
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int target = 2;
        System.out.println(Arrays.toString(search(arr,target)));
    }
    static int[] search(int[][] arr, int target){
        int r = 0;
        int c = arr[0].length - 1;
        while( r < arr.length && c >= 0 ){
            if( arr[r][c] == target){
                return new int[]{r,c};
            }else if( arr[r][c] < target){
                r++;
            }else{
                c--;
            }
        }
        return new int[] {-1, -1};
    }
}