class Solution {
    public int maxArea(int[] heights) {
        int N = heights.length;
        int maxWater = 0;
        for(int l = 0; l < N - 1; l++) {
            for(int r = l + 1; r < N; r++) {
                maxWater = Math.max(maxWater, Math.min(heights[l], heights[r]) * (r - l));
            }
        }
        return maxWater;
    }
}
