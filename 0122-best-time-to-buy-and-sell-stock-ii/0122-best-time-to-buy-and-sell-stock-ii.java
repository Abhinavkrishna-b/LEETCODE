class Solution {
    //You can buy and sell stocks multiple time in a day
    public int maxProfit(int[] prices) {
        int profit = 0;
        int buy = prices[0];
        for(int i=1;i<prices.length;i++){
            if(prices[i] > buy){
                profit += (prices[i] - buy);
            }
            buy = prices[i];
        }
        return profit;
    }
}
