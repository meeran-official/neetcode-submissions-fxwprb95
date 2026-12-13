class Solution {
    public int maxSubArray(int[] nums) {
        int max = nums[0];
        int cur = 0;
        for(int num : nums) {
            cur += num;
            max = Math.max(max, cur);
            cur = Math.max(cur, 0);
        }
        return max;
    }
}
