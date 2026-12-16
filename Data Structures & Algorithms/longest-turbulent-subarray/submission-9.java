class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int N = arr.length;
        int[][] dp = new int[N][2];
        for(int i = 0; i < N; i++) {
            dp[i][0] = dp[i][1] = 1;
        }
        int maxLen = 1;
        for(int i = 1; i < N; i++) {
            if(arr[i] > arr[i - 1]) {
                dp[i][1] += dp[i - 1][0];
            } else if(arr[i] < arr[i - 1]) {
                dp[i][0] += dp[i - 1][1];
            }
            maxLen = Math.max(maxLen, dp[i][0]);
            maxLen = Math.max(maxLen, dp[i][1]);
        }
        return maxLen;
    }
}