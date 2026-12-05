class Solution {
    public int maxProfit(int[] prices) {
        
        int min_price = Integer.MAX_VALUE;
        int profit = 0;

        for(int i = 0; i< prices.length; i++){
            profit = Math.max(profit, prices[i] - min_price);
            min_price = Math.min(prices[i], min_price);
        }

        return profit;
    }
}
