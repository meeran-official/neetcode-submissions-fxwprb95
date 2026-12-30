class Solution {
    public int pivotIndex(int[] nums) {
        int N = nums.length;
        // int[] rSum = new int[N + 1];
        int lSum = 0, tot = 0, rSum;
        // for (int i = N - 1; i >= 0; i--) {
        //     rSum[i] = rSum[i + 1] + nums[i];
        // }
        for (int num : nums) tot += num;        
        for (int i = 0; i < N; i++) {
            rSum = tot - lSum - nums[i];
            if(lSum == rSum) return i;
            lSum += nums[i];
        }
        return -1;
    }
}