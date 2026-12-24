class Solution {
    int[][] neigs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {-1, -1}, {1, 1}, {-1, 1}, {1, -1}};
    int[][] grid;
    int M, N;
    public int shortestPathBinaryMatrix(int[][] grid) {
        this.grid = grid;
        M = grid.length; N = grid[0].length;
        if(grid[0][0] == 1 || grid[M - 1][N -1] == 1) return -1;
        return bfs(0, 0);
    }
    private int bfs(int r, int c) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[] {r, c, 1});
        grid[r][c] = 1;
        int len = 0;
        while(!q.isEmpty()) {
            int[] poll = q.poll();
            r = poll[0]; c = poll[1]; len = poll[2];
            if(r == M - 1 && c == N - 1) return len;
            for(int[] n : neigs) {
                int dr = r + n[0], dc = c + n[1];
                if(Math.min(dr, dc) < 0 || dr == M || dc == N || grid[dr][dc] == 1) continue;
                q.offer(new int[] {dr, dc, len + 1});
                grid[r][c] = 1;
            }
        }
        return -1;
    }
}