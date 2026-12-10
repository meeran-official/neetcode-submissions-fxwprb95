class Solution {
    int M, N;
    public int uniquePathsWithObstacles(int[][] grid) {
        M = grid.length; N = grid[0].length;
        if(grid[0][0] == 1 || grid[M - 1][N - 1] == 1) return 0;
        grid[M - 1][N - 1] = 1;
        for(int r = M - 1; r >= 0; r--) {
            for(int c = N - 1; c >=0; c--) {
                if(r == M - 1 && c == N - 1) continue;
                if(grid[r][c] == 1) {
                    grid[r][c] = 0;
                } else {
                    grid[r][c] += (r + 1 < M ? grid[r + 1][c] : 0) + (c + 1 < N ? grid[r][c + 1] : 0);
                }
            }
        }
        return grid[0][0];
    }
}