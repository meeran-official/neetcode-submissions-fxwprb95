class Solution {
    public int pivotIndex(int[] nums) {
        int N = nums.length;
        int[] prefix = new int[N], postfix = new int[N];
        int cur1 = 0, cur2 = 0;
        for(int i = 0; i < N; i++) {
            cur1 += nums[i];
            cur2 += nums[N - 1 - i];
            prefix[i] = cur1;
            postfix[N - 1 - i] = cur2;
        }
        for(int i = 0; i < N; i++) {
            if(prefix[i] == postfix[i]) return i;
        }
        return -1;
    }
}