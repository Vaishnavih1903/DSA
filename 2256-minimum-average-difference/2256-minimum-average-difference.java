class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long totalsum=0;
        for(int num:nums){
            totalsum+=num;

        }
        long prefixsum=0;
        long mindiff=Long.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            prefixsum+=nums[i];
            long leftavg=prefixsum/(i+1);
            long rightavg=0;
            if(i!=n-1){
                rightavg=(totalsum-prefixsum)/(n-i-1);
            }

            long diff=Math.abs(rightavg-leftavg);
            if(diff<mindiff){
                mindiff=diff;
                ans=i;
            }
        }
        return ans;
    }
}