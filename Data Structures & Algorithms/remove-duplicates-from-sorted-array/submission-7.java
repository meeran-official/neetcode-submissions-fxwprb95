class Solution {
    public int removeDuplicates(int[] nums) {
        int l = 0, r = 0;
        int N = nums.length;
        while (r < N) {
            nums[l] = nums[r];
            while (r < N && nums[r] == nums[l]) {
                r++;
            }
            l++;
        }
        return l;
    }
}