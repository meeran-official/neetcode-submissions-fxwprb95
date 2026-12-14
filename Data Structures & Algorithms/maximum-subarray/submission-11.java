class Solution {
    public int maxSubArray(int[] nums) {
        int cur = 0;
        int max = nums[0];
        for(int num : nums) {
            cur = Math.max(0, cur);
            cur += num;
            max = Math.max(max, cur);
        }
        return max;
    }
}
