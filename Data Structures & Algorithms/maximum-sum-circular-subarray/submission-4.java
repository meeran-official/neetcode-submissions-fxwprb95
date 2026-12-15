class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int globMin = nums[0], globMax = nums[0];
        int curMin = 0, curMax = 0, tot = 0;
        for(int num : nums) {
            curMax = Math.max(num, num + curMax);
            curMin = Math.min(num, num + curMin);
            globMax = Math.max(globMax, curMax);
            globMin = Math.min(globMin, curMin);
            tot += num;
        }
        return globMax > 0 ? Math.max(globMax, tot - globMin) : globMax;
    }
}