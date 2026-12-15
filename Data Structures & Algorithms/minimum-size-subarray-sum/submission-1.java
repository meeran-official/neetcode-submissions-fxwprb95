class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int N = nums.length;
        int l = 0, curSum = 0, len = Integer.MAX_VALUE;
        for(int r = 0; r < N; r++) {
            curSum += nums[r];
            while(curSum >= target) {
                len = Math.min(len, r - l + 1);
                curSum -= nums[l++];
            }
        }
        return len == Integer.MAX_VALUE ? 0 : len;
    }
}