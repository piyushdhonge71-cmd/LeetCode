class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum = 0;
        double avg = 0;
        double maxAvg = Integer.MIN_VALUE;

        for(int i=0; i<k; i++){
            sum += nums[i];         // calculating the first k element sum
        }
        maxAvg = sum/k;

        for(int i=k; i<nums.length; i++){
            sum += nums[i] - nums[i-k];   // adding the new element in the sum and remove the old element
            avg = sum/k;
            maxAvg = Math.max(maxAvg, avg);   // calculating the maximum average
        }

        return maxAvg;
    }
}