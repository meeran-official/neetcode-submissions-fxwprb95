class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int l = 0, len = 1;
        int N = arr.length;
        boolean isFirst = true, wasGreat = false, wasLess = false;
        int prevSign = 0, curSign = 0;
        for(int r = 0; r < N - 1; r++) {
            if(arr[r] == arr[r + 1]) {
                l = r + 1;
                prevSign = 0;
                continue;
            }
            curSign = arr[r] < arr[r + 1] ? -1 : 1;
            if(curSign == prevSign) {
                l = r;
                r--;
                prevSign = 0;
                continue;
            }
            prevSign = curSign;
            len = Math.max(len, r + 1 - l + 1);
        }
        return len;
    }
}