class Solution {

    private int[] getFreqArr(String str) {
        final int[] freqArr = new int[26];
        for (char strChar: str.toCharArray()) {
            freqArr[strChar-'a']++;
        }
        return freqArr;
    }

    private String getFreqKey(String str) {
        final StringBuilder strBldr = new StringBuilder();
        final int[] freqArr = getFreqArr(str);
        for (int i=0; i<26; i++) {
            strBldr.append(freqArr[i]);
            strBldr.append('-');
        }
        return strBldr.toString();
    }

    public List<List<String>> groupAnagrams(String[] strs) {
        final Map<String, List<String>> freqStrsMap = new HashMap<>();
        for (String str: strs) {
            final String freqKey = getFreqKey(str);
            // System.out.println(freqKey);
            freqStrsMap.computeIfAbsent(freqKey, k -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(freqStrsMap.values());
    }
}
