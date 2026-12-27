class Solution {
    public boolean isPalindrome(String s) {
        int N = s.length();
        int r = N - 1, l = 0;
        while (l <= r) {
            if (!isAlphaNum(s.charAt(l))) {
                l++;
                continue;
            }
            if (!isAlphaNum(s.charAt(r))) {
                r--;
                continue;
            }
            if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }
    private boolean isAlphaNum(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }
}
