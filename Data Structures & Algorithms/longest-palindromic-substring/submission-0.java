class Solution {
    public String longestPalindrome(String s) {
        final int slen = s.length();
        if (slen == 1) return s;
        final boolean[][] isPalindrome = new boolean[slen][slen];
        for (int i=0; i<slen; i++) {
            isPalindrome[i][i] = true;
        }
        String longestPalindrome = s.substring(0, 1);
        for (int i=0; i<slen-1; i++) {
            if (s.charAt(i) == s.charAt(i+1)) {
                isPalindrome[i][i+1] = true;
                longestPalindrome = s.substring(i, i+2);
            }
        }
        for (int i=2; i<slen; i++) {
            for (int j=0; j<slen-i; j++) {
                int k = j+i;
                isPalindrome[j][k] = isPalindrome[j+1][k-1] 
                    && s.charAt(j) == s.charAt(k);
                if (isPalindrome[j][k]) longestPalindrome = s.substring(j, k+1);
            }
        }
        return longestPalindrome;
    }
}
