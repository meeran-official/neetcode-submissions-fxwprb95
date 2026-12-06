class Solution {
    Map<Integer, Integer> cache = new HashMap<>();
    public int rob(int[] nums) {
        return dfs(nums, 0);
    }
    private int dfs(int[] nums, int i) {
        if(i >= nums.length) return 0;
        if(cache.containsKey(i)) return cache.get(i);
        cache.put(i, Math.max(dfs(nums, i + 1), (dfs(nums, i + 2)) + nums[i]));
        return cache.get(i);
    }
}
