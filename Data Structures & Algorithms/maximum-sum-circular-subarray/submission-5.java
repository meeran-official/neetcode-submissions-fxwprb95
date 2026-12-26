class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int cMax, cMin, gMax, gMin, tot;
        cMin = cMax = gMin = gMax = tot = nums[0];
        for(int i = 1; i < nums.length; i++) {
            cMin = Math.min(nums[i], nums[i] + cMin);
            cMax = Math.max(nums[i], nums[i] + cMax);
            gMin = Math.min(gMin, cMin);
            gMax = Math.max(gMax, cMax);
            tot += nums[i];
        }
        return gMax < 0 ? gMax : tot - gMin;
    }
}