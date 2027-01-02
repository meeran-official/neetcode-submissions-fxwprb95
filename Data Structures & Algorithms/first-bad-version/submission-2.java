/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    private int res;
    public int firstBadVersion(int n) {
        res = 0;
        return bSearch(1, n);
        // return res;
    }
    private int bSearch(int l, int r) {
        if (l >= r) return l;
        int m = l + (r - l) / 2;
        if (isBadVersion(m)) return bSearch(l, m);
        else return bSearch(m + 1, r);
    }
}
