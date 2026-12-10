class Solution {
    public int uniquePaths(int m, int n) {
        int[] row = new int[n];
        Arrays.fill(row, 1);
        for(int i = m - 2; i >= 0; i--) {
            int[] tRow = new int[n];
            tRow[n - 1] = 1;
            for(int j = n - 2; j >= 0; j--) {
                tRow[j] = tRow[j + 1] + row[j];
            }
            row = tRow;
        }
        return row[0];
    }
}
