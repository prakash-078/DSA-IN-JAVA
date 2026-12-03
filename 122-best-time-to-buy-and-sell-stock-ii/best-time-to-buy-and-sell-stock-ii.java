class Solution {
    public int maxProfit(int[] prices) {
        int[][] dp=new int[prices.length][2];
        for(int row[]:dp)
        {
            Arrays.fill(row,-1);
        }
        return solve(prices,0,1,dp);
    }

    public static int solve(int[] arr,int i,int buy,int[][] dp)
    {
        if(i==arr.length) return 0;
        if(dp[i][buy]!=-1) return dp[i][buy];
        int profit=0;
        if(buy==1)
        {
            profit=Math.max(-arr[i]+solve(arr,i+1,0,dp),0+solve(arr,i+1,1,dp));
        }
        else
        {
            profit=Math.max(arr[i]+solve(arr,i+1,1,dp),0+solve(arr,i+1,0,dp));
        }

        return dp[i][buy]=profit;
    }
}