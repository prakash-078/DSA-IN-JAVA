class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m=triangle.size();
        int n=triangle.get(m-1).size();
        int[][] dp=new int[m][n];
        for(int[] row:dp)
        {
            Arrays.fill(row,Integer.MAX_VALUE);
        }
        return solve(triangle,0,0,dp);


    }

    public static int solve(List<List<Integer>> grid,int i,int j,int[][] dp)
    {   
        
        if(i==grid.size()-1)  return grid.get(i).get(j);
        if(dp[i][j]!=Integer.MAX_VALUE)  return dp[i][j];
        

        int down=grid.get(i).get(j)+solve(grid,i+1,j,dp);
        int right=grid.get(i).get(j)+solve(grid,i+1,j+1,dp);

        return dp[i][j]=Math.min(down,right);
    }
}