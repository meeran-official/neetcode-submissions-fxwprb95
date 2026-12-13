class Solution {
    public int reverseBits(int n) {
        int res = 0;
        String bin = Integer.toBinaryString(n);
        bin = reverse(bin);
        while(bin.length() < 32) {
            bin += "0";
        }
        long decimal = Long.parseLong(bin, 2);
        System.out.println(decimal);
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
