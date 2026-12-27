class Solution {
    public int removeDuplicates(int[] nums) {
        Set<Integer> uniq = new HashSet<>();
        int l = 0;
        int N = nums.length;
        for (int r = 0; r < N; r++) {
            if(uniq.contains(nums[r])) continue;
            uniq.add(nums[r]);
            nums[l++] = nums[r];
        }
        return l;
    }
}