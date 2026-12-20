class Solution {
    int minRate;
    int h;
    int[] piles;
    public int minEatingSpeed(int[] piles, int h) {
        this.h = h; this.piles = piles;
        minRate = Integer.MAX_VALUE;
        int max = Arrays.stream(piles).max().getAsInt();
        bSearch(1, max);
        return minRate;
    }
    private void bSearch(int l, int r) {
        if(l > r) return;
        int m = l + (r - l) / 2;
        int calc = calc(m);
        if(calc < 0) {
            bSearch(l, m - 1);
        } else {
            bSearch(m + 1, r);
        }
    }
    private int calc(int rate) {
        long time = 0;
        for(int pile : piles) {
            time += (long) Math.ceil((double) pile / rate);
        }
        minRate = time <= h ? Math.min(minRate, rate) : minRate;
        return time <= h ? -1 : 1;
    }
}

