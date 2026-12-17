class Solution {
    public int subarraySum(int[] nums, int k) {
        int N = nums.length;
        int[] prefix = new int[N + 1];
        prefix[0] = 0;
        int cur = 0;
        for(int i = 1; i <= N; i++) {
            prefix[i] = prefix[i - 1] + nums[i - 1];
        }
        int res = 0;
        for(int i = 1; i <= N; i++) {
            for(int j = 0; j < i; j++) {
                if(prefix[i] - prefix[j] == k) res++;
            }
        }
        return res;
    }
}