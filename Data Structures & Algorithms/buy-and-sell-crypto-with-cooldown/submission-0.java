//3-state DP
class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int hold=-prices[0];
        int sold=0;
        int rest=0;

        for(int i=1;i<n;i++){
            int prevHold=hold;
            int prevSold=sold;
            int prevRest=rest;

            //buy or continue holding
            hold=Math.max(prevHold,prevRest-prices[i]);

            //sell the stock today
            sold=prevHold+prices[i];

            //stay at rest or enter cooldown
            rest=Math.max(prevRest,prevSold);
        }
        return Math.max(sold,rest);
    }
}
