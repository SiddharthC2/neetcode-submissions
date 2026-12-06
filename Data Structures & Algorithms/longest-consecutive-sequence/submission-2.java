class Solution {
    public int longestConsecutive(int[] nums) {
        final Set<Integer> numSet = new HashSet<>();
        for (int num: nums) {
            numSet.add(num);
        }
        final Set<Integer> starterSet = new HashSet<>();
        for (int num: numSet) {
            if (!numSet.contains(num-1)) starterSet.add(num);
        }
        int longestConsecutiveSeq = 0, currSeq = 0;
        for (int num: starterSet) {
            currSeq = 0;
            while (numSet.contains(num)) {
                currSeq++;
                num++;
            }
            longestConsecutiveSeq = Math.max(longestConsecutiveSeq, currSeq);
        }
        return longestConsecutiveSeq;
    }
}
