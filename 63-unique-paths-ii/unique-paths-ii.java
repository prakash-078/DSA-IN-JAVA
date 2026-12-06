class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int i=obstacleGrid.length;
        int j=obstacleGrid[0].length;
        int[][] dp=new int[i][j];

        return solve(obstacleGrid,i-1,j-1,dp);

    }

    public static int solve(int[][] grid,int i,int j,int[][] dp)
    {
        if((i>=0 && j>=0 && grid[i][j]==1)|| (i<0 || j<0)) return 0;
        if(i==0 && j==0) return dp[i][j]=1;
        if(dp[i][j]!=0) return dp[i][j];

        int up=solve(grid,i-1,j,dp);
        int left=solve(grid,i,j-1,dp);

        return dp[i][j]=up+left;

    }
}