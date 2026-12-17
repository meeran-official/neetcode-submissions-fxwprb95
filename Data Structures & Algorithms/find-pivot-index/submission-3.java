class Solution {
    public int pivotIndex(int[] nums) {
        int N = nums.length;
        int leftSum = 0, rightSum = 0, tot = 0;
        for(int num : nums) {
            tot += num;
        }
        for(int i = 0; i < N; i++) {
            rightSum = tot - leftSum - nums[i];
            if(leftSum == rightSum) return i;
            leftSum += nums[i];
        }
        return -1;
    }
}