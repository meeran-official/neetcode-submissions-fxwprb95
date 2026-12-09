class Solution {
    int m, n;
    int[][] grid;
    Map<String, Integer> memo;
    public int uniquePathsWithObstacles(int[][] grid) {
        m = grid.length; n = grid[0].length;
        this.grid = grid;
        this.memo = new HashMap<>();
        return dfs(0, 0);
    }
    private int dfs(int r, int c) {
        if(r == m || c == n) return 0;
        if(grid[r][c] == 1) return 0;
        if(r == m - 1 && c == n - 1) return 1;
        String key = r + "," + c;
        if(memo.containsKey(key)) return memo.get(key);
        memo.put(key, dfs(r + 1, c) + dfs(r, c + 1));
        return memo.get(key);
    }
}