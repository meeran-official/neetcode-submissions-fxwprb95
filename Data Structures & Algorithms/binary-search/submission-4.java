class Solution {
    public int search(int[] nums, int target) {
        return dfs(nums, target, 0, nums.length - 1);
    }
    private int dfs(int[] nums, int targ, int l, int r) {
        if(l > r) return -1;
        int m = l + (r - l) / 2;
        if(nums[m] == targ) {
            return m;
        } else if(targ > nums[m]) {
            return dfs(nums, targ, m + 1, r);
        } else {
            return dfs(nums, targ, l, m - 1);
        }
    }
}
