class Solution {
    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int[] dp=new int[nums.length];
        Arrays.fill(dp,-1);
        dp[0]=nums[0];
        
         return solve(nums,nums.length-1,dp);
    }

    public static int  solve(int[] nums,int i,int[] dp)
    {
         if(i<0) return 0;
        if(dp[i]!=-1) return dp[i];
       

        int pick=nums[i]+solve(nums,i-2,dp);
        int notpick=0+solve(nums,i-1,dp);

        dp[i]=Math.max(pick,notpick);
        return dp[i];
    }
}