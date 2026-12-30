class Solution {
    public int pivotIndex(int[] nums) {
        int N = nums.length;
        int[] rSum = new int[N + 1];
        int lSum = 0;
        for (int i = N - 1; i >= 0; i--) {
            rSum[i] = rSum[i + 1] + nums[i];
        }
        for (int i = 0; i < N; i++) {
            if(lSum == rSum[i + 1]) return i;
            lSum += nums[i];
        }
        return -1;
    }
}