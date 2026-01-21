public class OrderAgnosticsBS {
    public static void main(String[] args) {
        int[] arr = {100, 90, 80, 70, 67, 57, 40};  // descending order
        int target = 90;
        int ans = binarySearch(arr,target);
        System.out.println(ans);
    }

    static int binarySearch(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        // to find out whether the array is sorted in ascending order or descending order
        boolean isAsc = arr[start] < arr[end];

        while( start <= end){
            int mid = start + ( end - start ) / 2;

            if ( arr[mid] == target){
                return mid;
            }

            if(isAsc){
                if(arr[mid] > target){
                    end = mid - 1;
                } else{
                    start = mid + 1;
                }
            } else {
                if(arr[mid] < target){    // descending order  --- target greater
                    end = mid - 1;     // left greater --- right smaller
                } else{
                    start = mid + 1;
                }
            }
        }
        return -1;
    }
}
