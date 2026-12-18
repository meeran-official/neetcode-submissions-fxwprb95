class Solution {
    public int findDuplicate(int[] nums) {
        int s = 0, f = 0;
        int N = nums.length;
        while(s < N) {
            f += 2;
            f = f % N;
            if(nums[s] == nums[f]) return nums[s];
            s++;
        }
        return -1;
    }
}
