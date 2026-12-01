class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m=s1.length();
        int n=s2.length();

        //length check
        if(m+n!=s3.length()){
            return false;
        }
        boolean[][] dp=new boolean[m+1][n+1];
        //base case
        dp[0][0]=true;

        //first column:using only s1
        for(int i=1;i<=m;i++){
            dp[i][0]=dp[i-1][0] && s1.charAt(i-1)==s3.charAt(i-1);
        }

        //first row:using only s2
        for(int j=1;j<=n;j++){
            dp[0][j]=dp[0][j-1] && s2.charAt(j-1)==s3.charAt(j-1);
        }

        //fill the dp table
        for(int i=1;i<=m;i++){
            for(int j=1;j<=n;j++){
                char target=s3.charAt(i+j-1);

                boolean takeS1=dp[i-1][j] && s1.charAt(i-1)==target;
                boolean takeS2=dp[i][j-1] && s2.charAt(j-1)==target;
                dp[i][j]=takeS1||takeS2;
            }
        }
        return dp[m][n];
    }
}
