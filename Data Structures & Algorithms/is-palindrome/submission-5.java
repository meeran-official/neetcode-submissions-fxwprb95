class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        char[] chars = s.toCharArray();
        int N = s.length();
        int r = N - 1;
        while(l < r) {
            if(!Character.isLetterOrDigit(chars[l])) {
                l++;
                continue;
            }
            if(!Character.isLetterOrDigit(chars[r])) {
                r--;
                continue;
            }
            if(Character.toUpperCase(chars[r]) != Character.toUpperCase(chars[l])) return false;
            l++;
            r--;
        }
        return true;
    }
}
