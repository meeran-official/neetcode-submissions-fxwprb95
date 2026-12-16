class Solution {
    public int removeDuplicates(int[] nums) {
        int l = 0;
        int N = nums.length;
        Set<Integer> uniq = new HashSet<>();
        for(int r = 0; r < N; r++) {
            if(!uniq.contains(nums[r])) {
                uniq.add(nums[r]);
                nums[l] = nums[r];
                l++;
            }
        }
        return l;
    }
}