class Solution {
    public int[] replaceElements(int[] arr) {
        int max = -1;
        int N = arr.length;
        for(int i = N - 1; i >= 0; i--) {
            int cur = arr[i];
            arr[i] = max;
            max = Math.max(max, cur);
        }
        return arr;
    }
}