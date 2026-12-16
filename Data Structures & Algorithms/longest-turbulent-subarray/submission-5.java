class Solution {
    Map<String, Integer> memo;
    public int maxTurbulenceSize(int[] arr) {
        memo = new HashMap<>();
        int N = arr.length;
        int maxLen = 1;
        for(int i = 0; i < N - 1; i++) {
            maxLen = Math.max(maxLen, dfs(arr, i, true));
            maxLen = Math.max(maxLen, dfs(arr, i, false));
        }
        return maxLen;
    }
    private int dfs(int[] arr, int i, boolean sign) {
        if(i == arr.length - 1) return 1;
        int res = 1;
        if(memo.containsKey(i + "," + sign)) return memo.get(i + "," + sign);
        if(sign && arr[i] > arr[i + 1]
            || !sign && arr[i] < arr[i + 1]) {
                res += dfs(arr, i + 1, !sign);
            }
        memo.put(i + "," + sign, res);
        return res;
    }
}