class Solution {
    public int lastStoneWeightII(int[] stones) {
        int n=stones.length;
        int tot=0;
        for(int num:stones){
            tot+=num;
        }
        
        int target=tot/2;
        
        int[][]dp=new int[n][target+1];
        
        for(int i=stones[0];i<=target;i++){
            dp[0][i]=stones[0];
        }

        for(int i=1;i<n;i++){
            for(int j=0;j<=target;j++){
                int npick=dp[i-1][j];

                int pick=0;
                if(stones[i]<=j){
                    pick=stones[i]+dp[i-1][j-stones[i]];
                }

                dp[i][j]=Math.max(pick,npick);
            }
        }
        return tot-2*dp[n-1][target];
    }
   
    
}