class Solution {
    public int orangesRotting(int[][] grid) {
        int M = grid.length, N = grid[0].length;
        int[][] neigs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        Queue<Queue<int[]>> qList = new ArrayDeque<>();
        int fresh = 0, time = 0;
        for (int r = 0; r < M; r++) {
            for (int c = 0; c < N; c++) {
                if (grid[r][c] == 1) {
                    fresh++;
                } else if(grid[r][c] == 2) {
                    Queue<int[]> q = new ArrayDeque<>();
                    q.offer(new int[] {r, c});
                    qList.offer(q);
                }
            }
        }
        while (!qList.isEmpty()) {
            for(int k = qList.size(); k > 0; k--) {
                Queue<int[]> q = qList.poll();
                for (int i = q.size(); i > 0; i--) {
                    int[] poll = q.poll();
                    int r = poll[0], c = poll[1];
                    for(int[] n : neigs) {
                        int dr = r + n[0], dc = c + n[1];
                        if(Math.min(dr, dc) < 0 || dr == M || dc == N || grid[dr][dc] != 1) continue;
                        System.out.printf("dr:%s dc:%s %n", dr, dc);
                        grid[dr][dc] = 2;
                        fresh--;
                        q.offer(new int[] {dr, dc});
                    }                
                }
                if(!q.isEmpty()) qList.offer(q);
            }
            if (!qList.isEmpty()) time++;
        }
        
        return fresh > 0 ? -1 : time;
    }
}
