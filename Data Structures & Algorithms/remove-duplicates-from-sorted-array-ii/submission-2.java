class Solution {
    public int removeDuplicates(int[] nums) {
        int N = nums.length;
        int l = 2;
        for (int r = 2; r < N; r++) {
            if (nums[l] != nums[l - 2]) l++;
            else if (nums[r] != nums[l]) nums[l++] = nums[r];
        }
        return l;
    }
}