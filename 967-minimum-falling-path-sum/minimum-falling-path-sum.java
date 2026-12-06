class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] dp=new int[m][n];
        for(int i=0;i<n;i++)
        {
            dp[0][i]=matrix[0][i];
        }

        for(int i=1;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                int up=dp[i-1][j];
                int leftd=Integer.MAX_VALUE/2;
                int rightd=Integer.MAX_VALUE/2;
                if(j>0)
                {
                    leftd=dp[i-1][j-1];
                }
                if(j<n-1)
                {
                    rightd=dp[i-1][j+1];
                }
                dp[i][j]=matrix[i][j]+Math.min(up,Math.min(leftd,rightd));
            }
        }
        int min=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            min=Math.min(min,dp[m-1][i]);
        }
        return min;
    }
}