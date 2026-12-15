class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int N = nums.length;
        int l = 0, curSum = 0, len = 9999;
        for(int r = 0; r < N; r++) {
            curSum += nums[r];
            while(curSum >= target) {
                len = Math.min(len, r - l + 1);
                curSum -= nums[l++];
            }
        }
        return len == 9999 ? 0 : len;
    }
}