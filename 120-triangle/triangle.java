class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int m=triangle.size();
        int n=triangle.get(m-1).size();
        int[][] dp=new int[m][n];
        dp[0][0]=triangle.get(0).get(0);

        for(int i=1;i<m;i++)
        {
            for(int j=0;j<=i;j++)
            {
                int down=Integer.MAX_VALUE;
                if(j<i)
                {
                    down=triangle.get(i).get(j)+dp[i-1][j];
                }
                int leftd=Integer.MAX_VALUE/2;
                if(j>0)
                {
                      leftd=triangle.get(i).get(j)+dp[i-1][j-1];
                }

                dp[i][j]=Math.min(down,leftd);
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