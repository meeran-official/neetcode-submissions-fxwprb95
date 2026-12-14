class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int N = nums.length;        
        int max = nums[0];
        for(int i = 0; i < N; i++) {
            int x = i;
            int cur = 0;
            for(int j = 0; j < N; j++) {
                cur = Math.max(0, cur);
                cur += nums[x];
                max = Math.max(max, cur);
                x = (x + 1) % N;
            }
        }
        return max;
    }
}