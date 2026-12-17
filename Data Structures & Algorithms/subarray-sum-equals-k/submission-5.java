class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int cur = 0, res = 0;
        for(int num : nums) {
            cur += num;
            res += map.getOrDefault(cur - k, 0);
            map.merge(cur, 1, Integer::sum);
        }
        return res;
    }
}