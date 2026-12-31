class Solution {
    public int[] productExceptSelf(int[] nums) {
        int sum = 0;
        int lPrd = 1, N = nums.length;
        int[] res = new int[N];
        int[] rPrd = new int[N + 1];
        rPrd[N] = 1;
        for (int i = N - 1; i >= 0; i--) {
            rPrd[i] = nums[i] * rPrd[i + 1];
        }
        for (int i = 0; i < N; i++) {
            res[i] = lPrd * rPrd[i + 1];
            lPrd *= nums[i];
        }
        return res;
    }
}  
