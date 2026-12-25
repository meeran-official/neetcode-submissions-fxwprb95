class Solution {
    int M, N;
    int[][] grid;
    int[][] neigs;
    Map<String, Integer> memo;
    public int uniquePaths(int m, int n) {
        memo = new HashMap<>();
        M = m; N = n;
        grid = new int[M][N];
        neigs = new int[][] {{0, 1}, {1, 0}};
        return dfs(0, 0);
    }
    private int dfs(int r, int c) {
        if(r == M || c == N) return 0;
        if(r == M - 1 && c == N - 1) return 1;
        if(memo.containsKey(r + "," + c)) return memo.get(r + "," + c);
        memo.put(r + "," + c, dfs(r + 1, c) + dfs(r, c + 1));
        return memo.get(r + "," + c);
    }
}
