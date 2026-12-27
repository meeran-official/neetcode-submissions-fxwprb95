class Solution {
    int N;
    Map<String, Integer> memo;
    int[] arr;
    public int maxTurbulenceSize(int[] arr) {
        this.arr = arr;
        int res = 0;
        memo = new HashMap<>();
        N = arr.length;
        for(int i = 0; i < arr.length; i++) {
            res = Math.max(res, Math.max(dfs(i, true), dfs(i, false)));        
        }
        return res;
    }
    private int dfs(int i, boolean sign) {
        if(i + 1 == N) return 1;
        if(memo.containsKey(i + "," + sign)) return memo.get(i + "," + sign);
        int res = 1;
        if(sign && arr[i] > arr[i + 1] || !sign && arr[i] < arr[i + 1]) {
            res += dfs(i + 1, !sign);
        }
        memo.put(i + "," + sign, res);
        return memo.get(i + "," + sign);
    }
}