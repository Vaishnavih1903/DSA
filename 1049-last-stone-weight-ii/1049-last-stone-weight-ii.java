class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n=stones.length;
        int tot=0;
        for(int num:stones){
            tot+=num;
        }
        
        int target=tot/2;
        
        int[][]dp=new int[n][target+1];
        
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return tot-2*solve(target,stones,n-1,dp);
    }
    int solve(int target,int[]stones,int idx,int[][]dp){
        if(idx==0){
            if(stones[0]<=target){
                return stones[0];
            }
            return 0;
        }
        if(dp[idx][target]!=-1){
            return dp[idx][target];
        }

        int pick=0;
        if(stones[idx]<=target){
            pick=stones[idx]+solve(target-stones[idx],stones,idx-1,dp);
        }
        int npick=solve(target,stones,idx-1,dp);
        return dp[idx][target]= Math.max(pick,npick);
    }
}