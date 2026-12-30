class NumMatrix {
    int[][] sumMat;
    public NumMatrix(int[][] matrix) {
        int M = matrix.length, N = matrix[0].length;
        sumMat = new int[M + 1][N + 1];
        for (int i = 0; i < M; i++) {
            int prefix = 0;
            for (int j = 0; j < N; j++) {
                prefix += matrix[i][j];
                sumMat[i + 1][j + 1] = prefix + sumMat[i][j + 1];
                // matrix[i][j] + sumMat[i][j + 1] + sumMat[i + 1][j] - sumMat[i][j];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        row1++; col1++; row2++; col2++;
        return sumMat[row2][col2] - sumMat[row1 - 1][col2] - sumMat[row2][col1 - 1] + sumMat[row1 - 1][col1 - 1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */