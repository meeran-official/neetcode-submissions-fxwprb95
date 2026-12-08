class Solution {
    public int uniquePaths(int m, int n) {
        int[] row = new int[n];
        Arrays.fill(row, 1);
        for(int i = 0; i < m - 1; i++) {
            int[] row2 = new int[n];
            row2[n - 1] = 1;
            for(int j = n - 2; j >=0; j--) {
                row2[j] = row2[j + 1] + row[j];
            }
            row = row2;
        }
        return row[0];
    }
}
