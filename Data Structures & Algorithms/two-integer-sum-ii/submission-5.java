class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length-1;
        int currSum;
        while (left < right) {
            currSum = numbers[left] + numbers[right];
            if (currSum == target) return new int[] {left+1, right+1};
            else if (currSum > target) right--;
            else left++;
        }
        return null;
    }
}
