class Solution {
    public int reverseBits(int n) {
        String bin = Integer.toBinaryString(n);
        StringBuilder sb = new StringBuilder(reverse(bin));
        while(sb.length() < 32) {
            sb.append("0");
        }
        long decimal = Long.parseLong(sb.toString(), 2);
        return (int) decimal;
    }
    private String reverse(String str) {
        int i = 0;
        int j = str.length() - 1;
        char[] chars = str.toCharArray();
        while(i < str.length() / 2) {
            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
            i++;
            j--;
        }
        return new String(chars);
    }
}
