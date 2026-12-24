class Solution {
    public int maxProfit(int[] prices) {
        int currMin = prices[0], maxProfit = 0, curr = 0, n = prices.length;
        while (curr < n) {
            maxProfit = Math.max(maxProfit, prices[curr] - currMin);
            currMin = Math.min(currMin, prices[curr]);
            curr++;
        }
        return maxProfit;
    }
}
