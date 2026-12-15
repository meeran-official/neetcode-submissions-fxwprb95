class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int min = nums[0], max = nums[0];
        int cMin = 0, cMax = 0, tot = 0;
        for(int num : nums) {
            cMax = Math.max(num, num + cMax);
            cMin = Math.min(num, num + cMin);
            min = Math.min(min, cMin);
            max = Math.max(max, cMax);
            tot += num;
        }
        return tot - min;
    }
}