class Solution {
    int M, N;
    char[][] grid;
    public int numIslands(char[][] grid) {
        this.grid = grid;
        M = grid.length; N = grid[0].length;
        int count = 0;
        for (int r = 0; r < M; r++) {
            for (int c = 0; c < N; c++) {
                if (grid[r][c] == '0') continue;
                dfs(r, c);
                count++;
            }
        }
        return count;
    }
    private void dfs(int r, int c) {
        grid[r][c] = '0';
        int[][] neigs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] n : neigs) {
            int dr = r + n[0], dc = c + n[1];
            if(Math.min(dr, dc) < 0 || dr == M || dc == N || grid[dr][dc] == '0') continue;
            dfs(dr, dc);
        }
    }
}
