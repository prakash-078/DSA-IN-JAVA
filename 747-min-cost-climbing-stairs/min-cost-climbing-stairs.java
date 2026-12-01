class Solution {
    public int minCostClimbingStairs(int[] cost) {
      int n=cost.length;
      int[] dp=new int[n];
      Arrays.fill(dp,-1);
      dp[0]=cost[0];
      dp[1]=cost[1];
      return Math.min(solve(n-1,cost,dp),solve(n-2,cost,dp));
        
    }

    public static int solve(int i,int[] cost,int[] dp)
    {
        if(dp[i]!=-1) return dp[i];
        return dp[i]=cost[i]+Math.min(solve(i-1,cost,dp),solve(i-2,cost,dp));
    }

}