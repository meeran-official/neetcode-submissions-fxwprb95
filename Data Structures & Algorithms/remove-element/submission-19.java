class Solution {
    public int removeElement(int[] nums, int val) {
        int N = nums.length;
        int l = 0, r = 0;
        while(r < N) {
            if(nums[r] != val) {
                nums[l] = nums[r];
                l++;
            }
            r++;
        }
        return l;
    }
}