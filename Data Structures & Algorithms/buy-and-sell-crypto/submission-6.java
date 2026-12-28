class Solution {
    public int maxProfit(int[] prices) {

        int left = 0;
        int biggestProfit = 0;

        for(int right = 1; right < prices.length; right ++){

            int sellPrice = prices[right];
            int buyPrice = prices[left];
            int profit = sellPrice - buyPrice;

            if(sellPrice < buyPrice){
                left = right;
                continue;
            }

            if(profit > biggestProfit){
                biggestProfit = profit;
            }

        } 

        return biggestProfit;       
    }
}
