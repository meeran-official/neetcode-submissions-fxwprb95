class Solution {
    public int characterReplacement(String s, int k) {
        int N = s.length();
        int res = 0;
        int l = 0, r = 0;
        int maxFreq = 0;
        Map<Character, Integer> freq = new HashMap<>();
        while(r < N) {
            freq.merge(s.charAt(r), 1, Integer::sum);
            maxFreq = Math.max(maxFreq, freq.get(s.charAt(r)));
            if((r - l + 1) - maxFreq <= k) {
                res = Math.max(res, r - l + 1);
                r++;
            } else {
                freq.merge(s.charAt(l), -1, Integer::sum);
                // maxFreq = Math.max(maxFreq, freq.get(s.charAt(l)));
                freq.merge(s.charAt(r), -1, Integer::sum);
                // maxFreq = Math.max(maxFreq, freq.get(s.charAt(r)));
                l++;
            }
        }
        return res;
    }
}
