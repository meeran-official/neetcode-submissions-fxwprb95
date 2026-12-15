class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int N = arr.length;
        threshold *= k;
        int sum = 0, res = 0;
        for(int r = 0; r < N; r++) {
            sum += arr[r];
            if(r >= k - 1) {
                if(sum >= threshold) res++;
                sum -= arr[r - k + 1];
            } 
        }
        return res;
    }
}