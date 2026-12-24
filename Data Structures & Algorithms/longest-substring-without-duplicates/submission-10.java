class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length(), left = 0, right = 0;
        int maxLength = 0;
        Set<Character> seenChars = new HashSet<Character>();
        while (right < n) {
            char currChar = s.charAt(right);
            while (seenChars.contains(currChar)) {
                seenChars.remove(s.charAt(left));
                left++;
            }
            seenChars.add(currChar);
            maxLength = Math.max(maxLength, right-left+1);
            right++;
        }
        return maxLength;
    }
}
