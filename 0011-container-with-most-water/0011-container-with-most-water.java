class Solution {
    public int maxArea(int[] height) {
        int s = 0;
        int e = height.length-1;
        int maxArea = 0;

        while(s < e){

            int minHeight = Math.min(height[s], height[e]);
            int width = e - s;
            int area = minHeight * width;
            maxArea = Math.max(maxArea, area);

            if(height[s] < height[e]){     // ignore the small height
                s++;
            }
            else{
                e--;
            }
        }
        return maxArea;
    }
}