class Solution {
    int[][]dp=new int[103][103];
    public int minCost(int n, int[] cuts) {
        Arrays.sort(cuts);
        int m=cuts.length;
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        int[]ncuts=new int[m+2];
        ncuts[0]=0;
        for(int i=0;i<m;i++){
            ncuts[i+1]=cuts[i];
        }
        ncuts[m+1]=n;
        return solve(ncuts,0,m+1);
        
    }
    int solve(int[]cuts,int left,int right){
        if(right-left<2){
            return 0;
        }
        if(dp[left][right]!=-1){
            return dp[left][right];
        }
        int result=Integer.MAX_VALUE;
        for(int i=left+1;i<=right-1;i++){
            int cost=solve(cuts,left,i)+solve(cuts,i,right)+(cuts[right]-cuts[left]);
            result=Math.min(result,cost);
        }
        
        return dp[left][right]=result;
    }
}