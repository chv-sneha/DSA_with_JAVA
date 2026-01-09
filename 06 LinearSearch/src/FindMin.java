public class FindMin {
    public static void main(String[] args) {
        int[] arr = new int[] {11,2,3,4,5,6,7,8,9,10};
        System.out.println(min1(arr));
        System.out.println(min2(arr));
    }

    // Method - 1
    static int min1(int[] arr){
        int min = Integer.MAX_VALUE;
        for(int i = 0 ; i < arr.length ; i++ ){
            if(arr[i] < min){
                min = arr[i];
            }
        }
        return min;
    }

    // Method - 2
    // assume arr.length != 0
    // return the minimum value in the array
    static int min2(int[] arr) {
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < ans) {
                ans = arr[i];
            }
        }
        return ans;
    }

}
