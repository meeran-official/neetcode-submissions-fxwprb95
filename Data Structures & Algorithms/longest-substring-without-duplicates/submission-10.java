class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        char[] chars = s.toCharArray();
        Map<Character, Integer> map = new HashMap<>();
        int res = 0;
        for(int r = 0; r < s.length(); r++) {
            if(map.containsKey(chars[r]) && map.get(chars[r]) >= l) l = map.get(chars[r]) + 1;
            res = Math.max(res, r - l + 1);
            map.put(chars[r], r);
        }
        return res;
    }
}
