class Solution {
    public int subarraySum(int[] nums, int k) {
        int res = 0, N = nums.length, lSum = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int num : nums) {
            lSum += num;
            if (map.containsKey(lSum - k)) res += map.get(lSum - k);
            map.merge(lSum, 1, Integer::sum);
        }
        return res;
    }
}