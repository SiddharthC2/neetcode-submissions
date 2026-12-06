class Solution {
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length()-1;
        char lchar, rchar;
        while (left < right) {
            lchar = getValidChar(s.charAt(left));
            rchar = getValidChar(s.charAt(right));
            if (lchar == '.' && rchar == '.') {
                left++;
                right--;
                continue;
            }
            if (lchar == '.') {
                left++;
                continue;
            }
            if (rchar == '.') {
                right--;
                continue;
            }
            if (lchar != rchar) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    private char getValidChar(char c) {
        if (c >= 'a' && c <= 'z') {
            return c;
        } else if (c >= 'A' && c <= 'Z') {
            return (char) (c - 'A' + 'a');
        } else if (c >= '0' && c <= '9') {
            return c;
        } else {
            return '.';
        }
    }
}
