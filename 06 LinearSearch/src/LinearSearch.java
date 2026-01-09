public class LinearSearch {
    public static void main(String[] args) {
        int[] nums = {11, 14, 45, 67, 9};
        int target = 9;
        int res = linearSearch2(nums, target);
        System.out.println(res);
        boolean res2 = linearSearch3(nums, target);
        System.out.println(res2);
    }

    // return "true" if element is equal to target element
    // return false if element is not equal to target
    static boolean linearSearch3(int[] nums, int target) {
        if(nums == null){
            return false;
        }

        for(int idx : nums){
            if(idx == target){
                return true;
            }
        }
        return false;
    }


    // return element if it equals to the target element
    // else return -1
    static int linearSearch2(int[] nums, int target) {
        // If array is empty
        if(nums == null || nums.length == 0){
            return -1;
        }

        for(int element : nums){
            if(element == target){
                return element;
            }
        }
        return Integer.MAX_VALUE;   // because the target vale can be -1
    }


    // Search the target element in the array and return index
    // if element found return index
    // else return -1 ( index cannot be -1 )
    static int linearSearch1(int[] arr, int target){
        if(arr.length == 0){
            return -1;
        }
        // Iterate through the array
        for( int index = 0 ; index < arr.length ; index++){
            if(arr[index] == target){
               return index;

            }
        }
        return -1;
    }
}