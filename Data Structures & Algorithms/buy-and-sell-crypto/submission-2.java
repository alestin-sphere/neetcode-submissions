class Solution {
    public int maxProfit(int[] prices) {
        var l = 0;
        var r = 1;
        var max = 0;

        while (r < prices.length) {
            if (prices[l] < prices[r]) {
                max = Math.max(prices[r] - prices[l], max);
            } else {
                l = r;
            }

            r++;
        }

        return max;
    }
}
