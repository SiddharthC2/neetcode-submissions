class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0, left = 0, n = heights.length, right = n-1;
        int lheight, rheight;
        while (left < right) {
            lheight = heights[left];
            rheight = heights[right];
            maxArea = Math.max(maxArea, Math.min(lheight, rheight)*(right-left));
            if (lheight >= rheight) {
                right--;
            } else {
                left++;
            }
        }
        return maxArea;
    }
}
