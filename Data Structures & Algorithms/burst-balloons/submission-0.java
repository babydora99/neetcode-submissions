//Interval DP
class Solution {
    public int maxCoins(int[] nums) {
        int n=nums.length;

        //Add boundary ballons with value 1
        int[] arr=new int[n+2];

        arr[0]=1;
        arr[n+1]=1;

        for(int i=0;i<n;i++){
            arr[i+1]=nums[i];
        }
        //dp[i][j]=maximum coins from ballons
        int[][] dp=new int[n+2][n+2];

        //gap represents the gap between boundaries
        for(int gap=2;gap<=n+1;gap++){
            for(int i=0;i+gap<=n+1;i++){
                int j=i+gap;

                //try every ballons as the last ballon
                for(int k=i+1;k<j;k++){
                    int coins=dp[i][k]+dp[k][j]+arr[i]*arr[k]*arr[j];
                    dp[i][j]=Math.max(dp[i][j],coins);
                }
            }
        }
        return dp[0][n+1];
    }
}
