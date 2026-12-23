class Solution {
    int[][] grid;
    int M, N;
    public int maxAreaOfIsland(int[][] grid) {
        this.grid = grid;
        M = grid.length; N = grid[0].length;
        int max = 0;
        for(int i = 0; i < M; i++) {
            for(int j = 0; j < N; j++) {
                if(grid[i][j] == 0) continue;
                max = Math.max(max, dfs(i, j));
            }
        }
        return max;
    }
    private int dfs(int r, int c) {
        grid[r][c] = 0;
        int res = 0;
        int[][] neigs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for(int[] n : neigs) {
            int dr = r + n[0], dc = c + n[1];
            if(Math.min(dr, dc) < 0 || dr == M || dc == N || grid[dr][dc] == 0) continue;
            res += dfs(dr, dc);
        }
        return res + 1;
    }
}
