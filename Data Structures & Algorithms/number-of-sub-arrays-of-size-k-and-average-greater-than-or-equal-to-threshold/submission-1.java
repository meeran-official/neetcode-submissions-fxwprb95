class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int N = arr.length;
        int l = 0, sum = 0, res = 0;
        for(int r = 0; r < N; r++) {
            sum += arr[r];
            if(r - l == k - 1) {
                if(sum / 3 >= threshold) res++;
                sum -= arr[l++];
            } 
        }
        return res;
    }
}