class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n + 1];
        for(int i = 0; i <= n; i++) {
            int t = i;
            int count = 0;
            while(t != 0) {
                count += (t & 1) == 1 ? 1 : 0;
                t >>= 1;
            }
            res[i] = count;
        }
        return res;
    }
}
