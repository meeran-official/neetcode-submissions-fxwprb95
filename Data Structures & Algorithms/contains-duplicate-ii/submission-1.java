class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l = 0;
        int N = nums.length;
        Set<Integer> unique = new HashSet<>();
        for(int r = 0; r < N; r++) {
            if(r - l > k) {
                unique.remove(nums[l]);
                l++;
            }
            if(unique.contains(nums[r])) return true;
            unique.add(nums[r]);
        }
        return false;
    }
}