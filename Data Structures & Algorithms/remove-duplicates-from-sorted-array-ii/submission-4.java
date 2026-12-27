class Solution {
    public int removeDuplicates(int[] nums) {
        int N = nums.length;
        if(N == 1) return nums[0];
        int l = 2;
        for (int r = 2; r < N; r++) {
            if(nums[r] != nums[l - 2]) nums[l++] = nums[r];
        }
        return l;
    }
}