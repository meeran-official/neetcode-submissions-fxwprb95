class Solution {
    public int removeDuplicates(int[] nums) {
        int l = 1;
        int N = nums.length;
        for(int r = 1; r < N; r++) {
            if(nums[r] != nums[r - 1]) {
                nums[l] = nums[r];
                l++;
            }
        }
        return l;
    }
}