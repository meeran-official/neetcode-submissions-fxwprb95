/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    private int res;
    public int firstBadVersion(int n) {
        res = 0;
        bSearch(1, n);
        return res;
    }
    private void bSearch(int l, int r) {
        if (l > r) return;
        int m = l + (r - l) / 2;
        if (isBadVersion(m)) {
            res = m;
            bSearch(l, m - 1);
        } else bSearch(m + 1, r);
    }
}
