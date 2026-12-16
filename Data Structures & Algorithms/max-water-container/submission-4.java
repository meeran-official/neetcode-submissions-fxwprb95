class Solution {
    public int maxArea(int[] heights) {
        int N = heights.length;
        int maxWater = 0;
        int l = 0, r = N - 1;
        while(l < r) {
            int totArea = Math.min(heights[l], heights[r]) * (r - l);
            maxWater = Math.max(maxWater, totArea);
            if(heights[l] < heights[r]) l++;
            else r--;
        }
        return maxWater;
    }
}
