class Solution {
    int[][] image;
    int color, M, N, srcCol;
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        this.image = image; this.color = color;
        M = image.length; N = image[0].length;
        srcCol = image[sr][sc];
        if(srcCol == color) return image;
        dfs(sr, sc);
        return image;
    }
    private void dfs(int r, int c) {
        image[r][c] = color;
        int[][] neigs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for(int[] n : neigs) {
            int dr = r + n[0], dc = c + n[1];
            if(Math.min(dr, dc) < 0 || dr == M || dc == N || image[dr][dc] != srcCol) continue;
            dfs(dr, dc);
        }
    }
}