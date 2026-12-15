class Solution {
    public int lengthOfLongestSubstring(String s) {
        int N = s.length();
        char[] chars = s.toCharArray();
        int l = 0, len = 0;
        Set<Character> set = new HashSet<>();
        for(int r = 0; r < N; r++) {
            while(set.contains(chars[r])) {
                set.remove(chars[l]);
                l++;
            }
            set.add(chars[r]);
            len = Math.max(len, r - l + 1);
        }   
        return len;
    }
}
