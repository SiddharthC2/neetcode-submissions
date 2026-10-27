class Solution {
    public int countSubstrings(String s) {
        final int slen = s.length();
        final boolean[][] isPalindrome = new boolean[slen][slen];
        int count = slen;
        for (int i=0; i<slen; i++) {
            isPalindrome[i][i] = true;
        }
        for (int i=0; i<slen-1; i++) {
            if (s.charAt(i) == s.charAt(i+1)) {
                isPalindrome[i][i+1] = true;
                count++;
            }
        }

        for (int i=2; i<slen; i++) {
            for(int j=0; j<slen-i; j++) {
                int k = j+i;
                if(s.charAt(j) == s.charAt(k) && isPalindrome[j+1][k-1]) {
                    isPalindrome[j][k] = true;
                    count++;
                }
            }
        }
        return count;
    }
}
