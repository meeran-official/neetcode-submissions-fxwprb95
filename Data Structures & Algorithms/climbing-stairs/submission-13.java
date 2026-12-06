class Solution {
    Map<Integer, Integer> cache = new HashMap<>();
    public int climbStairs(int n) {
        if(n == 0) return 1;
        if(n == -1) return 0;
        if(cache.containsKey(n)) return cache.get(n);
        cache.put(n, climbStairs(n - 1) + climbStairs(n - 2));
        return cache.get(n);
    }
}
