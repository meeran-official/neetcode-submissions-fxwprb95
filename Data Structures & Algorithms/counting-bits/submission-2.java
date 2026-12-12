class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n + 1];
        for(int i = 1; i <= n; i++) {
            int t = i;
            int count = 0;
            while(t != 0) {
                t &= t - 1;
                count++;
            }
            res[i] = count;
        }
        return res;
    }
}
