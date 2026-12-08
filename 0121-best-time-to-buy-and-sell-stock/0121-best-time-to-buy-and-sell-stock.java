class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int n = prices.length;
        int minprice = prices[0];
        for(int i = 1;i < n; i++){
            int profit = prices[i]-minprice;
            maxProfit = Math.max(maxProfit,profit);
            minprice = Math.min(prices[i],minprice); 
        }
        return maxProfit;
    }
}