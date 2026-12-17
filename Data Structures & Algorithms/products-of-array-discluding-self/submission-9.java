class Solution {
    public int[] productExceptSelf(int[] nums) {
        int N = nums.length;
        int[] prefix = new int[N], postfix = new int[N];
        int cur1 = 1, cur2 = 1;
        for(int i = 0; i < N; i++) {
            cur1 *= nums[i];
            prefix[i] = cur1;
            cur2 *= nums[N - 1 - i];
            postfix[N - 1 - i] = cur2;
        }
        int[] res = new int[N];
        for(int i = 0; i < N; i++) {
            res[i] = (i > 0 ? prefix[i - 1] : 1) * (i < N - 1 ? postfix[i + 1] : 1);
        }
        return res;
    }
}  
