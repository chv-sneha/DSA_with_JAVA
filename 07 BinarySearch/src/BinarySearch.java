
public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = { 12, 23, 34, 56, 67, 98};
        int target = 34;
        int ans = binarySearch(arr,target);
        System.out.println(ans);
    }

    // to find he index
    // return -1 if no elemnt found
    static int binarySearch(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;
        while( start <= end){

            // mid = ( start + end ) / 2 is incorrect because when u try to add
            // large integers it goes out of range and int cannot hold that
            // int mid = (start + end) / 2; // might be possible that (start + end) exceeds
            // the range of int in java

            int mid = start + ( end - start ) / 2;

            if ( arr[mid] == target){
                return mid;
            } else if(arr[mid] < target){
                start = mid + 1;
            } else{
                end = mid - 1;
            }
        }
        return -1;
    }
}
