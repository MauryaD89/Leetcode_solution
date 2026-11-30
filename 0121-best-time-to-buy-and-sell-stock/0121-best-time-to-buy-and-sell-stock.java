class Solution {
    public int maxProfit(int[] prices) {
     int maxprofit=0;
    int currentprofit=Integer.MAX_VALUE;

    for(int i=0;i<prices.length;i++){
    if(prices[i]<currentprofit){
        currentprofit=prices[i];
    }
    int profit=prices[i]-currentprofit;
    if(profit>maxprofit){
        maxprofit=profit;
    }
    }
    return maxprofit;
    }
}