class Solution {
    public int[] twoSum(int[] nums, int target) {
        final Map<Integer, Integer> numIdxMap = new HashMap<>();
        int diff;
        for (int i=0; i<nums.length; i++) {
            diff = target - nums[i];
            if (numIdxMap.containsKey(diff)) {
                return new int[] {numIdxMap.get(diff), i};
            }
            if (!numIdxMap.containsKey(nums[i])) {
                numIdxMap.put(nums[i], i);
            }
        }
        return null;
    }
}
