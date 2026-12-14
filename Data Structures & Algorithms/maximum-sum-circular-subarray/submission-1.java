class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int N = nums.length;        
        int max = nums[0];
        for(int i = 0; i < N; i++) {
            int cur = 0;
            for(int j = i; j < N + i; j++) {
                cur = Math.max(0, cur);
                cur += nums[j % N];
                max = Math.max(max, cur);
            }
        }
        return max;
    }
}