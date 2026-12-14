class Solution {
    public int maxSubArray(int[] nums) {
        int cur = 0;
        int max = nums[0];
        for(int num : nums) {
            cur += num;
            cur = Math.max(0, cur);
            max = Math.max(max, cur);
        }
        return max;
    }
}
