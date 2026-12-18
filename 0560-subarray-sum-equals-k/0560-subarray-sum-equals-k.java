class Solution {
    public int subarraySum(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int ans = 0;   // Counts the number of subarrays whose sum equals k
        int curr = 0;  // Stores the current prefix sum

        // Initialize with prefix sum 0 occurring once
        // This handles subarrays starting from index 0
        map.put(0, 1);

        for(int i : nums){
        
            curr += i;  // Calculate the current prefix sum

            // If (curr - k) exists, it means there are subarrays ending
            // at the current index whose sum is equal to k
            ans += map.getOrDefault(curr - k, 0);

            // Update the frequency of the current prefix sum
            map.put(curr, map.getOrDefault(curr, 0) + 1);
        }
        return ans;
    }
}