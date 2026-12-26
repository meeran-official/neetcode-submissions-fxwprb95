class Solution {
    public int characterReplacement(String s, int k) {
        char[] chars = s.toCharArray();
        int l = 0, r = 0;
        Map<Character, Integer> freq = new HashMap<>();
        int maxFreq = 1, res = 0;
        while(r < chars.length) {
            freq.merge(chars[r], 1, Integer::sum);
            maxFreq = Math.max(maxFreq, freq.get(chars[l]));
            maxFreq = Math.max(maxFreq, freq.get(chars[r]));
            if((r - l + 1) - maxFreq <= k) {
                res = Math.max(res, r - l + 1);
                r++;
            } else {
                if(freq.get(chars[l]) == maxFreq) maxFreq--;
                freq.merge(chars[l++], -1, Integer::sum);
                freq.merge(chars[r], -1, Integer::sum);
                // maxFreq = 0;
            }
        }       
        return res;
    }
}