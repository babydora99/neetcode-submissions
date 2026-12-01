//0/1 Knapsack + Counting DP.
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum=0;
        //calculate total sum
        for(int num:nums){
            sum+=num;
        }
        //check impossible conditions
        if(Math.abs(target)>sum){
            return 0;
        }
        if((sum+target)%2!=0){
            return 0;
        }
        int subsetSum=(sum+target)/2;
        int[] dp=new int[subsetSum+1];
        dp[0]=1;

        //count subsets with the required sum
        for(int num:nums){
            for(int j=subsetSum;j>=num;j--){
                dp[j]+=dp[j-num];
            }
        }
        return dp[subsetSum];
    }
}
