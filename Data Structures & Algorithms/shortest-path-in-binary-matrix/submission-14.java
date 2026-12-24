class Solution {
    int[][] neigs;
    int[][] grid;
    int M, N;
    public int shortestPathBinaryMatrix(int[][] grid) {
        this.grid = grid;
        neigs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}, {-1, -1}, {1, 1}, {-1, 1}, {1, -1}};
        M = grid.length; N = grid[0].length;
        if(grid[0][0] == 1 || grid[M - 1][N -1] == 1) return -1;
        if(M == 1 && N == 1) return 1;
        return bfs(0, 0);
    }
    private int bfs(int r, int c) {
        Queue<int[]> q1 = new LinkedList<>();
        Queue<int[]> q2 = new LinkedList<>();
        q1.offer(new int[] {r, c});
        q2.offer(new int[] {M - 1, N - 1});
        grid[r][c] = -1;
        grid[M - 1][N - 1] = -2;
        int len = 2;
        int v1 = -1, v2 = -2;
        while (!q1.isEmpty()) {
            for(int i = q1.size(); i > 0; i--) {
                int[] poll = q1.poll();
                r = poll[0]; c = poll[1];
                for(int[] n : neigs) {
                    int dr = r + n[0], dc = c + n[1];
                    if(Math.min(dr, dc) < 0 || dr == M || dc == N || grid[dr][dc] == v1 || grid[dr][dc] == 1) continue;        
                    System.out.printf("dr:%s dc:%s%n", dr, dc);
                    if(grid[dr][dc] == v2) return len;
                    q1.offer(new int[] {dr, dc});
                    grid[dr][dc] = v1;
                }
            }
            len++;
            Queue<int[]> tmp = q1;
            q1 = q2;
            q2 = tmp;
            int t = v1;
            v1 = v2;
            v2 = t;
        }
        return -1;
    }
}