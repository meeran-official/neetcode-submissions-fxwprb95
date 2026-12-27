class Solution {
    public int characterReplacement(String s, int k) {
        char[] chars = s.toCharArray();
        int l = 0;
        Map<Character, Integer> freq = new HashMap<>();
        int maxF = 1, res = 0;
        for(int r = 0; r < chars.length; r++) {
            freq.merge(chars[r], 1, Integer::sum);
            // maxF = Math.max(maxF, freq.get(chars[l]));
            maxF = Math.max(maxF, freq.get(chars[r]));
            while((r - l + 1) - maxF > k) {
                if(freq.get(chars[l]) == maxF) maxF--;
                maxF = Math.max(maxF, freq.get(chars[l]));
                // maxF = Math.max(maxF, freq.get(chars[r]));
                freq.merge(chars[l++], -1, Integer::sum);
            }
            res = Math.max(res, r - l + 1);
        }       
        return res;
    }
}