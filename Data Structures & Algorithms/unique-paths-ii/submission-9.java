class Solution {
    Map<String, Integer> memo;
    int[][] grid;
    int M, N;
    public int uniquePathsWithObstacles(int[][] grid) {
        memo = new HashMap<>();
        this.grid = grid;
        M = grid.length; N = grid[0].length;
        if(grid[0][0] == 1 || grid[M - 1][N - 1] == 1) return 0;
        return dfs(0, 0);
    }
    private int dfs(int r, int c) {
        if(r == M || c == N) return 0;
        if(r == M - 1 && c == N - 1) return 1;
        if(memo.containsKey(r + "," + c)) return memo.get(r + "," + c);
        if(grid[r][c] == 1) return 0;
        memo.put(r + "," + c, dfs(r + 1, c) + dfs(r, c + 1));
        return memo.get(r + "," + c);
    }
}