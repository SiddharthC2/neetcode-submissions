class Solution {
    public int trap(int[] height) {
        int n = height.length, water = 0;
        int[] leftMaxArr = new int[n], rightMaxArr = new int[n];
        leftMaxArr[0] = height[0];
        rightMaxArr[n-1] = height[n-1];
        for(int i=1; i<n; i++) {
            leftMaxArr[i] = Math.max(height[i], leftMaxArr[i-1]);
            rightMaxArr[n-1-i] = Math.max(height[n-1-i], rightMaxArr[n-i]);
        }
        for (int i=0; i<n; i++) {
            water += Math.max(0, Math.min(leftMaxArr[i], rightMaxArr[i])-height[i]);
        }
        return water;
    }
}
