class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int L=strs.length;
        int[][]count=new int[L][2];
        for(int i=0;i<L;i++){
            int zero=0;
            int one=0;
            for(char ch:strs[i].toCharArray()){
                if(ch=='0'){
                    zero++;
                }
                else{
                    one++;
                }
            }
            count[i][0]=zero;
            count[i][1]=one;
        }

        int[][]dp=new int[m+1][n+1];
        for(int i=0;i<L;i++){
            int zero=count[i][0];
            int one=count[i][1];


            for(int z=m;z>=zero;z--){
                for(int o=n;o>=one;o--){
                    dp[z][o]=Math.max(dp[z][o],1+dp[z-zero][o-one]);
                }
            }
        }
        return dp[m][n];
    }
}