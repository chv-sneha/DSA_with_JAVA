public class RBS {
    public static void main(String[] args) {
        int[] nums = {4,5,6,7,1,2,3};
        System.out.println(search(nums,6));
    }

    public static int search(int[] nums, int target){
        int pivot = findPivot(nums);
        // if you did not find pivot then , that means that array is not rotated
        if(pivot == -1){
            // just perform normal binary search
            return binarySearch(nums, target, 0, nums.length - 1);
        }
        // if pivot is found, then you have two sorted asc arrays on left and right of the pivot
        if(nums[pivot] == target){
            return pivot;
        }
        // if your target is greater than or equal to start, then you need not to go beyond pivot because
        // once after rotation they come forward also they are less than start definately
        if(target >= nums[0]){
            return binarySearch(nums, target, 0, pivot - 1);
        }
        return binarySearch(nums, target, pivot + 1, nums.length - 1);
    }

    static int binarySearch(int[] nums, int target, int start, int end){
        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums[mid] > target){
                end = mid - 1;
            }else if(nums[mid] < target){
                start = mid + 1;
            }else{
                return mid;
            }
        }
        return -1;
    }

    static int findPivot(int[] nums){
        int start = 0;
        int end = nums.length - 1;
        while(start <= end){
            int mid = start + (end - start) / 2;
            // four cases
            if( mid < end && nums[mid] > nums[mid + 1] ){
                return mid;
            }
            if( mid > start && nums[mid-1] > nums[mid] ){
                return mid - 1;
            }
            if( nums[start] <= nums[mid] ){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }

    static int findPivotWithDuplicates(int[] nums){
        int start = 0;
        int end = nums.length - 1;
        while( start <= end){
            int mid = start + (end - start) / 2;
            // 4 cases
            if( mid < end && nums[mid] > nums[mid + 1]){
                return mid;
            }
            if( mid > start && nums[mid - 1] > nums[mid]){
                return mid -1;
            }
            // skipping the duplicates part now
            // basically we have to ignore the start , end elements when start, end and mid elements are same
            if (nums[mid] == nums[start] && nums[mid] == nums[end]){
                // check id start is pivot and then ignore
                if(start < end && nums[start] > nums[start + 1]){
                   return start;
                }
                start++;
                // check is end is pivot , if yes return else skip it by decrementing
                if( end > start && nums[end - 1] > nums[end]){
                    return end;
                }
                end--;
            }
        }
        return -1;
    }
}


