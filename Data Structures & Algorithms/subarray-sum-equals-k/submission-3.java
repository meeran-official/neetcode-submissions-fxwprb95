class Solution {
    public int subarraySum(int[] nums, int k) {
        int N = nums.length;
        int[] prefix = new int[N], postfix = new int[N];
        int cur = 0;
        for(int i = 0; i < N; i++) {
            cur += nums[i];
            prefix[i] = cur;
        }
        cur = 0;
        for(int i = N - 1; i >= 0; i--) {
            cur += nums[i];
            postfix[i] = cur;
        }
        System.out.println(Arrays.toString(prefix));
        System.out.println(Arrays.toString(postfix));
        int res = 0;
        for(int i = 0; i < N; i++) {
            if(nums[i] == k) {
                res++;
            } else {
                res += prefix[i] == k ? 1 : 0;
                res += postfix[i] == k ? 1 : 0;
            }
        }
        return res;
    }
}