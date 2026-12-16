class Solution {
    public int trap(int[] height) {
        int N = height.length;
        int totArea = 0;
        int l = 0, r = N - 1;
        int maxL = 0, maxR = 0;
        Map<Integer, Integer> mapMaxR = new HashMap<>();
        for(int i = N - 2; i > 0; i--) {
            maxR = Math.max(maxR, height[i + 1]);
            mapMaxR.put(i, maxR);
        }
        for(int i = 1; i < N - 1; i++) {
            maxL = Math.max(maxL, height[i - 1]);
            if(height[i] >= maxL || height[i] >= mapMaxR.get(i)) continue;
            totArea += Math.min(maxL, mapMaxR.get(i)) - height[i];
        }
        return totArea;
    }
}
