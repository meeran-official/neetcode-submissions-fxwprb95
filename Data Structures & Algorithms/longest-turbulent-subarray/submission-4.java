class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int l = 0, len = 1;
        int N = arr.length;
        boolean isFirst = true, wasGreat = false, wasLess = false;
        int prevSign = 0, curSign = 0;
        for(int r = 0; r < N - 1; r++) {
            if(arr[r] > arr[r + 1]) curSign = 1;
            else if(arr[r] < arr[r + 1]) curSign = -1;
            else curSign = 0;
            if(curSign == 0 || curSign == prevSign) {
                if(curSign == 0) {
                    l = r + 1;
                } else {
                    l = r;
                    r--;
                }
                prevSign = 0;
                continue;
            }
            prevSign = curSign;
            len = Math.max(len, r + 1 - l + 1);
        }
        return len;
    }
}