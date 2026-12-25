class Solution {
    int[] nums;
    int N;
    Map<Integer, Integer> memo;
    public int rob(int[] nums) {
        memo = new HashMap<>();
        this.nums = nums;
        N = nums.length;
        return dfs(0);
    }
    private int dfs(int i) {
        if(i == N - 1) return nums[i];
        if(i == N) return 0;
        if(memo.containsKey(i)) return memo.get(i);
        memo.put(i, Math.max(dfs(i + 1), nums[i] + dfs(i + 2)));
        return memo.get(i);
    }
}
