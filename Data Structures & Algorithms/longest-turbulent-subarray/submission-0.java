class Solution {
    public int maxTurbulenceSize(int[] arr) {
        int l = 0, len = 0;
        int N = arr.length;
        boolean isFirst = true, wasGreat = false, wasLess = false;
        for(int r = 0; r < N - 1; r++) {
            if((isFirst || wasGreat) && arr[r] < arr[r + 1]) {
                isFirst = false;
                wasGreat = false;
                wasLess = true;
            } else if((isFirst || wasLess) && arr[r] > arr[r + 1]) {
                isFirst = false;
                wasLess = false;
                wasGreat = true;
            } else {
                l = r;
                isFirst = true;
                wasGreat = false;
                wasLess = false;
                if(arr[r] != arr[r + 1]) r--;
                else l++;
            }
            len = Math.max(len, r + 1 - l + 1);
        }
        return len;
    }
}