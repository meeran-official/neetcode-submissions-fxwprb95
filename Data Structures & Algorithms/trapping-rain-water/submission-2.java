class Solution {
    public int trap(int[] height) {
        int N = height.length;
        int[] sufMax = new int[N + 1];
        for (int i = N - 1; i >= 0; i--) {
            sufMax[i] = Math.max(height[i], sufMax[i + 1]);
        }
        int preMax = 0;
        int tot = 0;
        for(int i = 0; i < N; i++) {
            preMax = Math.max(preMax, height[i]);
            tot += Math.min(preMax, sufMax[i]) - height[i];
        }
        return tot;
    }
}
