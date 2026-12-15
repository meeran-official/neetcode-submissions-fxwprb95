class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        char[] chars = s.toCharArray();
        int N = s.length();
        int r = N - 1;
        while(l < r) {
            while(l < r && !isAlphaNum(chars[l])) {
                l++;
            }
            while(r > l && !isAlphaNum(chars[r])) {
                r--;
            }
            if(Character.toUpperCase(chars[r]) != Character.toUpperCase(chars[l])) return false;
            l++;
            r--;
        }
        return true;
    }
    private boolean isAlphaNum(char c) {
        return (c >= 'A' && c <= 'Z')
            || (c >= 'a' && c <= 'z')
            || (c >= '0' && c <= '9');
    }
}
