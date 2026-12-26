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
            while((r - l + 1) - maxFreq > k) {
                if(freq.get(chars[l]) == maxFreq) maxFreq--;
                maxFreq = Math.max(maxFreq, freq.get(chars[l]));
                maxFreq = Math.max(maxFreq, freq.get(chars[r]));
                freq.merge(chars[l++], -1, Integer::sum);
            }
            res = Math.max(res, r - l + 1);
            r++;
        }       
        return res;
    }
}