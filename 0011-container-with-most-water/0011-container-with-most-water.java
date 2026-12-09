class Solution {
    public int maxArea(int[] height) {
        int l = 0, r = height.length-1;
        int maxWater = 0;
        while(l < r){
            int h = Math.min(height[l],height[r]) * (r-l);
            maxWater = Math.max(maxWater, h);
            if(height[l] < height[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return maxWater;
    }
}