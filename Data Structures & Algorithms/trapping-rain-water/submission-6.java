class Solution {
    public int trap(int[] height) {
        int n = height.length, left = 0, right = n-1, leftMax = height[0], rightMax = height[n-1];
        int water = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }
}
