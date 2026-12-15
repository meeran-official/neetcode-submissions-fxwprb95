class Solution {
    public int lengthOfLongestSubstring(String s) {
        int N = s.length();
        char[] chars = s.toCharArray();
        int l = 0, len = 0;
        Map<Character, Integer> map = new HashMap<>();
        for(int r = 0; r < N; r++) {
            if(map.containsKey(chars[r]) && map.get(chars[r]) >= l) {
                l = map.get(chars[r]) + 1;
            }
            map.put(chars[r], r);
            len = Math.max(len, r - l + 1);
        }   
        return len;
    }
}
