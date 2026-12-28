class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[]diff=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int left=Math.max(0,i-lights[i]);
                int right=Math.min(n-1,i+lights[i]);

                diff[left]++;
                diff[right+1]--;
            }
        }

        int ans=0;
        int active=0;
        
       for(int i=0;i<n;i++){
        active+=diff[i];
        if(active==0){
            ans++;
            int pos=Math.min(i+1,n-1);
            int right=Math.min(pos+1,n-1);
            active++;
            diff[right+1]--;


        }
       }
       return ans;
    }
}