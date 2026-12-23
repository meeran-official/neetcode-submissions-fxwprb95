class Solution {
    int M, N;
    int[][] grid;
    Set<String> visit;
    public int countPaths(int[][] grid) {
        M = grid.length; N = grid[0].length;
        if(grid[0][0] == 1 || grid[M - 1][N - 1] == 1) return 0;
        visit = new HashSet<>();
        this.grid = grid;
        return dfs(0, 0);
    }
    private int dfs(int r, int c) {
        if(r == M - 1 && c == N - 1) {
            return 1;
        }
        visit.add(r + "," + c);
        int[][] neigs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int res = 0;
        for(int[] n : neigs) {
            int dr = r + n[0], dc = c + n[1];
            if(Math.min(dr, dc) < 0 || visit.contains(dr + "," + dc) 
                || dr == M || dc == N || grid[dr][dc] == 1) continue;
            res += dfs(dr, dc);
        }
        visit.remove(r + "," + c);
        return res;
    }
}
