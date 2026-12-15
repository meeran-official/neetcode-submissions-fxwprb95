class Solution {
    public int characterReplacement(String s, int k) {
        int N = s.length();
        int res = 0;
        for(int l = 0; l < N; l++) {
            int maxFreq = 0;
            Map<Character, Integer> freq = new HashMap<>();
            for(int r = l; r < N; r++) {
                freq.merge(s.charAt(r), 1, Integer::sum);
                maxFreq = Math.max(maxFreq, freq.get(s.charAt(r)));
                if((r - l + 1) - maxFreq <= k) {
                    res = Math.max(res, r - l + 1);
                }
            }
        }
        return res;
    }
}
