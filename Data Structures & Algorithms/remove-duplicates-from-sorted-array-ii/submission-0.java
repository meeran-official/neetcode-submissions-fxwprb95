class Solution {
    public int removeDuplicates(int[] nums) {
        int N = nums.length;
        int l = 0;
        Map<Integer, Integer> freq = new HashMap<>();
        for(int r = 0; r < N; r++) {
            if(!freq.containsKey(nums[r]) || freq.get(nums[r]) == 1) {
                freq.merge(nums[r], 1, Integer::sum);
                nums[l] = nums[r];
                l++;
            }
        }
        return l;
    }
}