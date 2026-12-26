class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int cMax, cMin, gMax, gMin, tot;
        cMin = cMax = tot = 0;
        gMin = gMax = nums[0];
        for(int num : nums) {
            cMin = Math.min(num, num + cMin);
            cMax = Math.max(num, num + cMax);
            gMin = Math.min(gMin, cMin);
            gMax = Math.max(gMax, cMax);
            tot += num;
        }
        System.out.printf("%s %s %s %s %s", cMin, cMax, gMin, gMax, tot);
        return gMax < 0 ? gMax : Math.max(tot - gMin, gMax);
    }
}