// ITERATION
class Solution { 
    public int maxTurbulenceSize(int[] arr) {
        int N = arr.length;
        int maxSize = 0, sign = -1, cnt = 0;
        for(int i = 0; i < N - 1; i++) {
            if(arr[i] > arr[i + 1]) {
                cnt = (sign == 0) ? cnt + 1 : 1;
                sign = 1;
            } else if(arr[i] < arr[i + 1]) {
                cnt = (sign == 1) ? cnt + 1 : 1;
                sign = 0;
            } else {
                cnt = 0;
                sign = -1;
            }
            maxSize = Math.max(maxSize, cnt);            
        }
        return maxSize + 1;
    }
}

//SLIDING-WINDOW
class SolutionC { 
    public int maxTurbulenceSize(int[] arr) {
        int N = arr.length;
        int r = 1, l = 0, maxSize = 1;
        String prev = ""; // try with empty string
        while(r < N) {
            // System.out.printf("%s %s %s %n", r, l, maxSize);
            if(prev != ">" && arr[r] > arr[r - 1]) {
                maxSize = Math.max(maxSize, r - l + 1);
                prev = ">";
                r++;
            } else if(prev != "<" && arr[r] < arr[r - 1]) {
                maxSize = Math.max(maxSize, r - l + 1);
                prev = "<";
                r++;
            } else {
                r = arr[r] == arr[r - 1] ? r + 1 : r;
                l = r - 1;
                prev = "";
            }
        }
        return maxSize;
    }
}
//BOTTOM-UP
class SolutionB { 
    public int maxTurbulenceSize(int[] arr) {
        int N = arr.length;
        int[][] dp = new int[N][2];
        for (int i = 0; i < N; i++) dp[i][0] = dp[i][1] = 1;
        int maxSize = 1;
        for (int i = 1; i < N; i++) {
            if (arr[i] > arr[i - 1]) dp[i][1] += dp[i - 1][0];
            else if (arr[i] < arr[i - 1]) dp[i][0] += dp[i - 1][1];
            // System.out.printf("%s %s %s %n", i, dp[i][0], dp[i][1]);
            maxSize = Math.max(maxSize, Math.max(dp[i][0], dp[i][1]));
        }
        return maxSize;
    }
}
//TOP-DOWN
class Solution2 {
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