class Solution {
    int M, N;
    public boolean searchMatrix(int[][] matrix, int target) {
        M = matrix.length; N = matrix[0].length;
        int[] row = bSearchRow(matrix, target, 0, matrix.length - 1);
        if(row.length == 0) return false;
        return bSearch(row, target, 0, row.length - 1);
    }
    private boolean bSearch(int[] row, int target, int l, int r) {
        if(l > r) return false;
        int m = (l + r) >> 1;
        if(target == row[m]) {
            return true;
        } else if (target > row[m]) {
            return bSearch(row, target, m + 1, r);
        } else {
            return bSearch(row, target, l, m - 1);
        }
    }
    private int[] bSearchRow(int[][] matrix, int target, int l, int r) {
        if(l > r) return new int[0];
        int m = (l + r) >> 1; // check by removing the bracket
        if(target >= matrix[m][0] && target <= matrix[m][N - 1]) {
            return matrix[m];
        } else if(target < matrix[m][0]) {
            return bSearchRow(matrix, target, l, m - 1);
        } else {
            return bSearchRow(matrix, target, m + 1, r);
        }
    }
}
