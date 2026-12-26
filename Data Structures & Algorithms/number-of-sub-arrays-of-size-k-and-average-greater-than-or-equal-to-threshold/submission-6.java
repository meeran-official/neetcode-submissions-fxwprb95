class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int l = 0, sum = 0, avg = 0, count = 0;
        threshold *= k;
        for(int r = 0; r < arr.length; r++) {
            sum += arr[r];
            if(r - l + 1 == k) {
                avg = sum;
                if(avg >= threshold) count++;
                sum -= arr[l++];
            }
        }
        return count;
    }
}