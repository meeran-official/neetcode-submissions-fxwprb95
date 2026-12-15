class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int l = 0, r = 0;
        int N = nums.length;
        Set<Integer> unique = new HashSet<>();
        while(r < N) {
            if(r - l > k) {
                unique.remove(nums[l]);
                l++;
            }
            if(unique.contains(nums[r])) return true;
            unique.add(nums[r]);
            r++;
        }
        return false;
    }
}