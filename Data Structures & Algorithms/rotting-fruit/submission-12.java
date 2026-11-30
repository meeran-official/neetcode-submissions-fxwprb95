class Solution {
    int R, C;
    public int orangesRotting(int[][] grid) {
        R = grid.length; C = grid[0].length;
        int time = 0, fresh = 0;
        Queue<int[]> q = new ArrayDeque<>();
        for(int r = 0; r < grid.length; r++) {
            for(int c = 0; c < grid[r].length; c++) {                
                if(grid[r][c] == 1) {
                    fresh++;
                } else if (grid[r][c] == 2) {
                    q.offer(new int[] {r, c});
                }
            }
        }
        while(fresh > 0 && !q.isEmpty()) {  
            for(int i = q.size(); i > 0; i--) {
                int[] cell = q.poll();
                int r = cell[0], c = cell[1];
                for(int[] n : neig()) {
                    int dr = r + n[0], dc = c + n[1];
                    if(invalid(grid, dr, dc)) continue;
                    grid[dr][dc] = 2;
                    q.offer(new int[] {dr, dc});
                    fresh--;
                }
            }  
            time++;
        }
        return fresh == 0 ? time : -1;
    }
    private boolean invalid(int[][] grid, int r, int c) {
        return Math.min(r, c) < 0 || r == R || c == C 
            || grid[r][c] != 1;
    }
    private int[][] neig() {
        return new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    } 
}
