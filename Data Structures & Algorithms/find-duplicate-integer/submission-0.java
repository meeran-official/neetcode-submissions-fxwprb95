class Solution {
    public int findDuplicate(int[] nums) {
        for(int num : nums) {
            if(nums[num - 1] == 0) return num;
            nums[num - 1] = 0;
        }
        return -1;
    }
}
 