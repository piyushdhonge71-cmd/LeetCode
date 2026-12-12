class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int sum = 0;
        int count = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) { // Expand the window using the right pointer

            sum += nums[right];

            while (sum >= target) {

                count = Math.min(count, right - left + 1);
                sum -= nums[left];    // Remove the leftmost element
                left++;
            }
        }

        if(count == Integer.MAX_VALUE){
            return 0;
        }
        return count;
    }
}