class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        int idx1 = 0, idx2, idx3, currSum;
        final int n = nums.length;
        List<List<Integer>> tripletList = new ArrayList<>();
        while (idx1 < n && nums[idx1] <= 0) {
            idx2 = idx1+1;
            idx3 = n-1;
            while (idx2 < idx3) {
                currSum = nums[idx1] + nums[idx2] + nums[idx3];
                if (currSum == 0) {
                    tripletList.add(List.of(nums[idx1], nums[idx2], nums[idx3]));
                    do {
                        idx2++;
                    } while (idx2 < n && nums[idx2] == nums[idx2-1]);
                    do {
                        idx3--;
                    } while (idx3 > idx2 && nums[idx3] == nums[idx3+1]);
                } else if (currSum > 0) {
                    do {
                        idx3--;
                    } while (idx3 > idx2 && nums[idx3] == nums[idx3+1]);
                } else {
                    do {
                        idx2++;
                    } while (idx2 < n && nums[idx2] == nums[idx2-1]);
                }
            }
            do {
                idx1++;
            } while (idx1 < n && nums[idx1] == nums[idx1-1]);
        }
        return tripletList;
    }
}
