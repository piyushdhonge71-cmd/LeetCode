class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int m = nums1.length;
        int n = nums2.length;
        int[] ans = new int[Math.min(m, n)];
        int s1 = 0;
        int s2 = 0;
        int k = 0;

        while(s1 < m && s2 < n){
            if(nums1[s1] == nums2[s2]){
                ans[k] = nums1[s1];
                k++;
                s1++;
                s2++;
            }
            else if(nums1[s1] < nums2[s2]){
                s1++;
            }
            else{
                s2++;
            }
        }
        return Arrays.copyOf(ans, k);
    }
}