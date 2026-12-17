class NumMatrix {
    int[][] sumMat;
    int M, N;
    public NumMatrix(int[][] matrix) {
        M = matrix.length; N = matrix[0].length;
        sumMat = new int[M + 1][N + 1];
        for(int r = 0; r < M; r++) {
            int prefix = 0;
            for(int c = 0; c < N; c++) {
                prefix += matrix[r][c];
                sumMat[r + 1][c + 1] = prefix + sumMat[r][c + 1];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        row1++; row2++; col1++; col2++;
        return sumMat[row2][col2] - sumMat[row1 - 1][col2] - sumMat[row2][col1 - 1] + sumMat[row1 - 1][col1 - 1];
    }
}

