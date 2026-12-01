class Solution {
    public int numDistinct(String s, String t) {
        int m=s.length();
        int n=t.length();

        int[][] dp=new int[m+1][n+1];

        //empty target can be formed in exactly one way
        for(int i=0;i<=m;i++){
            dp[i][0]=1;
        }
        //fill the dp table
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                //option 1:skip the curr char of s
                dp[i][j]=dp[i-1][j];
                //option 2:match curr char
                if(s.charAt(i-1)==t.charAt(j-1)){
                    dp[i][j]+=dp[i-1][j-1];
                }
            }
        }
        return dp[m][n];
    }
}
