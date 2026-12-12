class Solution {
    public int search(int[] nums, int target) {
        int s = 0;
        int e = nums.length - 1;

        while(s <= e){
            int m = s + (e-s)/2;
            
            if(nums[m] == target){
                return m;
            }
            else if(nums[s] <= nums[m]){      // Check whether the left half is sorted
                if(nums[s] <= target && target < nums[m]){   // Check if target lies within left sorted half
                    e = m - 1;
                }
                else{
                    s = m + 1;
                }
            }
            else{                           // Otherwise, the right half is sorted
                if(nums[m] < target && target <= nums[e]){   // Check if target lies within right sorted half
                    s = m + 1;
                }
                else{
                    e = m - 1;
                }
            }
        }
        return -1;
    }
}