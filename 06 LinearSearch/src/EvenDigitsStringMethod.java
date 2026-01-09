class Solution {
    public int findNumbers(int[] nums) {
        int count = 0;

        for (int num : nums) {
            if (String.valueOf(num).length() % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}

/*
How it works (Quick Explanation)

Convert each number to a string
Find its length (number of digits)
If digit count is even, increase count

⏱ Complexity
Time Complexity: O(n)
Space Complexity: O(1) (extra space ignored )

 */