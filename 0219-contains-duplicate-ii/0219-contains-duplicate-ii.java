class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<nums.length; i++){

            if(i > k){                  //checks the out of k condition
                set.remove(nums[i-k-1]);
            }

            if(set.contains(nums[i])){   //it chaeck if elements is already exist 
                return true;
            }

            set.add(nums[i]);
        }
        return false;
    }
}