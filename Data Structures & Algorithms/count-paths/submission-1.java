class Solution {
    int m, n;
    public int uniquePaths(int m, int n) {
        this.m = m; this.n = n;
        return dfs(0, 0);
    }
    Map<String, Integer> cache = new HashMap<>();
    private int dfs(int r, int c) {
        if(r == m || c == n) return 0;
        if(r == m - 1 && c == n - 1) return 1;
        if(cache.containsKey(r + "," + c)) return cache.get(r + "," + c);
        cache.put(r + "," + c, dfs(r + 1, c) + dfs(r, c + 1));
        return cache.get(r + "," + c);
    }
}
