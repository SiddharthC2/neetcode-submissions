class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length(), left = 0, right = 0;
        int maxLength = 0;
        Map<Character, Integer> charIdxMap = new HashMap<>();
        while (right < n) {
            char currChar = s.charAt(right);
            Integer currIdx = charIdxMap.get(currChar);
            if (currIdx != null && currIdx >= left) {
                left = currIdx+1;
            }
            charIdxMap.put(currChar, right);
            maxLength = Math.max(maxLength, right-left+1);
            right++;
        }
        return maxLength;
    }
}
