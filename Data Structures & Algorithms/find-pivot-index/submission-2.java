class Solution {
    public int pivotIndex(int[] nums) {
        int N = nums.length;
        int[] prefix = new int[N + 1];
        int cur = 0;
        for(int i = 0; i < N; i++) {
            cur += nums[i];
            prefix[i + 1] = cur;
        }
        for(int i = 0; i < N; i++) {
            if(prefix[i] == prefix[N] - prefix[i + 1]) return i;
        }
        return -1;
    }
}