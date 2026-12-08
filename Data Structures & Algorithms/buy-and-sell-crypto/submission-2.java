class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;
        int profit = 0;
        for(int r = 0; r < prices.length; r ++){
            if(prices[r] < prices[left]){
                left = r;
            }else {
                profit = Math.max(profit, prices[r] - prices[left]);
            }
        }

        return profit;
        
    }
}
