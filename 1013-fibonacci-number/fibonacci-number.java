class Solution {
    public int fib(int n) {
       int[] dp=new int[n+1];
       return fibonaci(n,dp);
    }

    public int fibonaci(int n,int[] dp)
    {
        if(n==1) return 1;
        if(n==0) return 0;
        if(dp[n]!=0) return dp[n];
        return dp[n]=fibonaci(n-1,dp)+fibonaci(n-2,dp);
    }
}