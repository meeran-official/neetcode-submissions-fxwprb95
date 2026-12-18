class Solution {
    public int findDuplicate(int[] nums) {
        int s = 0, f = 0;
        int N = nums.length;
        while(s < N) {
            f += 2;
            f = f % N;
            if(s != f && nums[s] == nums[f]) return nums[s];
            s++;
        }

        s = 0; f = 1;
        while(s < N) {
            f += 2;
            f = f % N;
            if(s != f && nums[s] == nums[f]) return nums[s];
            s++;
        }
        return -1;
    }
}
