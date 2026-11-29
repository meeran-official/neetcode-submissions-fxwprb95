class Solution {
    int R, C;
    public int orangesRotting(int[][] grid) {
        R = grid.length; C = grid[0].length;
        int minute = 0;
        int fresh = 0;
        Queue<Queue<int[]>> queues = new LinkedList<>();
        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[r].length; c++) {                
                if(grid[r][c] != 2) {
                    fresh++;
                    continue;
                }
                Queue<int[]> q = new LinkedList<>();
                q.offer(new int[] {r, c});
                queues.offer(q);
                grid[r][c] = -1;
            }
        }
        System.out.println("fresh: " + fresh);
        while(true) {  
            for(int i = queues.size(); i > 0; i--) {
                Queue<int[]> q = queues.poll();
                int rotten = bfs(q, grid);
                fresh -= rotten;
                if(!q.isEmpty()) queues.offer(q);
            }  
            if(queues.isEmpty()) break;
            minute++;
        }
        return fresh > 0 ? -1 : minute;
    }
    private int bfs(Queue<int[]> q, int[][] grid) {
        int rotten = 0;
        for(int i = q.size(); i > 0; i--) {
            int[] cell = q.poll();
            int r = cell[0], c = cell[1];
            for(int[] n : neig()) {
                int dr = r + n[0], dc = c + n[1];
                if(invalid(grid, dr, dc)) continue;
                grid[dr][dc] = -1;
                q.offer(new int[] {dr, dc});
                rotten++;
            }
        }
        return rotten;
    }
    private boolean invalid(int[][] grid, int r, int c) {
        return Math.min(r, c) < 0 || r == R || c == C 
            || grid[r][c] == 0 || grid[r][c] == -1;
    }
    private int[][] neig() {
        return new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    } 
}
