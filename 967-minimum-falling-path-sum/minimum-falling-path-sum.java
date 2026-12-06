class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] dp=new int[m][n];
        for(int[] row:dp)
        {
            Arrays.fill(row,Integer.MAX_VALUE);
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            min=Math.min(min,solve(matrix,m-1,i,dp));
        }

        return min;

    }

    public int solve(int[][] grid,int i,int j,int[][] dp)
    {
        if(j<0 || j>=grid[0].length)
        {
            return Integer.MAX_VALUE/2;
        }
        if(i==0) return grid[i][j];
        if(dp[i][j]!=Integer.MAX_VALUE) return dp[i][j];

       int up=grid[i][j]+solve(grid,i-1,j,dp);
       int leftd=grid[i][j]+solve(grid,i-1,j-1,dp);
       int rightd=grid[i][j]+solve(grid,i-1,j+1,dp);

       return dp[i][j]=Math.min(up,Math.min(leftd,rightd));
    }
}