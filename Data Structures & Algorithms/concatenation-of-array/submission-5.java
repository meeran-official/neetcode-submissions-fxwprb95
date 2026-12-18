class Solution {
    public int[] getConcatenation(int[] nums) {
        int N = nums.length;
        int[] res = new int[N * 2];
        for(int i = 0; i < N; i++) {
            res[i] = res[i + N] = nums[i];
        }
        return res;
    }
}