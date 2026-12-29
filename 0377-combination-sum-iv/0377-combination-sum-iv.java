class Solution {
    int[][]dp=new int[201][1001];
    public int combinationSum4(int[] nums, int target) {
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return solve(0,nums,target);
    }
    int solve(int i,int[]nums,int target){
        if(target==0){
            return 1;
        }
        if(i>=nums.length || target<0){
            return 0;
        }
        if(dp[i][target]!=-1){
            return dp[i][target];
        }
        int take=solve(0,nums,target-nums[i]);
        int skip=solve(i+1,nums,target);

        return dp[i][target]=skip+take;
    }
}