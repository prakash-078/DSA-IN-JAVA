class Solution {
    public int tribonacci(int n) {
        if(n==0) return 0;
        if(n<=2) return 1;
        int[] dp=new int[n+1];
        Arrays.fill(dp,-1);
        dp[0]=0;
        dp[1]=1;
        dp[2]=1;
        return solve(n,dp);
    }

    public static int solve(int n,int[] dp)
    {
        if(dp[n]!=-1) return dp[n];
        if(n>2)
        {
            return dp[n]=solve(n-1,dp)+solve(n-2,dp)+solve(n-3,dp);
        }
        else
        {
            return dp[n];
        }
    }
}