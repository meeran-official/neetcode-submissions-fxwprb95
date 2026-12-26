class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min = Integer.MAX_VALUE;
        int l = 0, preSum = 0;
        for(int r = 0; r < nums.length; r++) {
            preSum += nums[r];
            while(preSum >= target) {
                min = Math.min(min, r - l + 1);
                if(min == 1) return min;
                preSum -= nums[l++];
            }
        }
        return min == Integer.MAX_VALUE ? 0 : min;
    }
}