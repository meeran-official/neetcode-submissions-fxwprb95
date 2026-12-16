class Solution {
    public int[] twoSum(int[] nums, int target) {
        int N = nums.length;
        int l = 0, r = N - 1;
        while(l < r) {
            if(nums[l] + nums[r] > target) {
                r--;
            } else if(nums[l] + nums[r] < target) {
                l++;
            } else {
                return new int[] {l + 1, r + 1};
            }
        }
        return new int[] {-1, -1};
    }
}
