class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int N = nums.length;
        int[] rightMax = new int[N];
        rightMax[N - 1] = nums[N - 1];
        int rightSum = nums[N - 1];
        for(int i = N - 2; i >= 0; i--) {
            rightSum += nums[i];
            rightMax[i] = Math.max(rightMax[i + 1], rightSum);
        }
        int curMax = 0;
        int maxSum = nums[0];
        int leftSum = 0;
        for(int i = 0; i < N; i++) {
            curMax = Math.max(0, curMax) + nums[i];
            leftSum += nums[i];
            maxSum = Math.max(maxSum, curMax);
            if(i + 1 < N) maxSum = Math.max(maxSum, leftSum + rightMax[i + 1]);
        }
        return maxSum;
    }
}