class Solution {
    int m, n;
    public int uniquePaths(int m, int n) {
        this.m = m; this.n = n;
        return dfs(0, 0);
    }
    private dfs(int r, int c) {
        if(r == m || c == n) return 0;
        if(r == m - 1 && c == n - 1) return 1;
        return dfs(r + 1, c) + dfs(r, c + 1);
    }
}
