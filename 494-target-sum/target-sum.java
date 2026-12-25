class Solution {
    public int findTargetSumWays(int[] nums, int target) {
       return solve(0,nums,target,0); 
    }

    public static int solve(int index,int[] nums,int target,int sum)
    {
        if(index==nums.length)
        {
            return sum==target?1:0;
        }

        int add=solve(index+1,nums,target,sum+nums[index]);
        int subtract=solve(index+1,nums,target,sum-nums[index]);
        return add+subtract;
    }
}