public class SearchInMountainArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2,3,4,5, 4 , 3, 2};
        int target = 2;
        System.out.println(search(arr, target));
    }
    static int  search (int [] arr, int target){
        int peak = peakIndexInMountainArray(arr);
        int firstTry = binarySearch(arr, target, 0, peak);
        if(firstTry != -1){
            return firstTry;
        }
        return binarySearch(arr, target, peak, arr.length - 1);
    }

    public static int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while(start < end){
            int mid = start + ( end - start ) /2;
            if( arr[mid] > arr[mid + 1]){
                // then you are in decreasing part , ie left side you have to search
                // start will be same, but then end becomes mid
                // hence that will be your answer
                end = mid;
            }else{
                // then you are in teh incresing part of an array
                // search on the right side, when mid + 1 is greater then no need of mid only
                // start will be your mid + 1 and end is asual
                start = mid + 1;
            }
        }
        // Both above econdition will be checked and then u will end up with an element where start and mid
        // will be pointing to same element , Hence start becomes your answer
        return start;
    }


    static int binarySearch(int[] arr, int target, int start , int end) {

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
