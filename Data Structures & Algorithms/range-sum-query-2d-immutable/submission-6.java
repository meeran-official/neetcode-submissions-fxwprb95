class NumMatrix {
    int[][] prefix;
    int M, N;
    public NumMatrix(int[][] matrix) {
        M = matrix.length; N = matrix[0].length;
        prefix = new int[M][N];
        for(int i = 0; i < M; i++) {
            for(int j = 0; j < N; j++) {
                int cur = 0;
                cur += matrix[i][j];
                cur += i > 0 ? prefix[i - 1][j] : 0;
                cur += j > 0 ? prefix[i][j - 1] : 0;
                cur -= i > 0 && j > 0 ? prefix[i - 1][j - 1] : 0;
                prefix[i][j] = cur;
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        int res = prefix[row2][col2];
        res -= row1 > 0 ? prefix[row1 - 1][col2] : 0;
        res -= col1 > 0 ? prefix[row2][col1 - 1] : 0;
        res += row1 > 0 && col1 > 0 ? prefix[row1 - 1][col1 - 1] : 0;
        return res;
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */