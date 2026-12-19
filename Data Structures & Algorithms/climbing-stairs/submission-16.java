class Solution {
    public int climbStairs(int n) {
        int x = 1, y = 1;
        for(int i = 2; i <= n; i++) {
            int tmp = x + y;
            x = y;
            y = tmp;
        }
        return y;
    }
}

//top-down
class Solution2 {
    Map<Integer, Integer> memo = new HashMap<>();
    public int climbStairs(int n) {
        if(n == 0 || n == 1) return 1;
        if(memo.containsKey(n)) return memo.get(n);
        memo.put(n, climbStairs(n - 1) + climbStairs(n - 2));
        return memo.get(n);
    }
}
