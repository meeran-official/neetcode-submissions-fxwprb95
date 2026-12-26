class Solution {
    public int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE;
        int cur = 0;
        for(int num : nums) {
            cur = Math.max(cur, 0);
            cur += num;
            max = Math.max(max, cur);
        }
        return max;
    }
}
