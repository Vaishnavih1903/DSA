class Solution {
    public int maxSubArray(int[] nums) {
        int max=nums[0];
        int currentsum=0;

        for(int i=0;i<nums.length;i++){
            currentsum=currentsum+nums[i];

            max=Math.max(currentsum,max);

            if(currentsum<0){
                currentsum=0;
            }
        }
        return max;
        
    }
}