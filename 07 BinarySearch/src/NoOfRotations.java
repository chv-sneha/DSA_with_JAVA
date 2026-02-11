public class NoOfRotations {
    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7,8, 0, 1, 2, 3};
        System.out.println(rotations(nums));
    }
    static int rotations(int[] nums){
        int pivot = findPivot(nums);
        return pivot + 1;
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
