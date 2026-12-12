class Solution {
    public long maxProduct(int[] nums) {
        long max = Integer.MIN_VALUE;
        long secondmax = Integer.MIN_VALUE;
        long min = Integer.MAX_VALUE;
        long secmin = Integer.MAX_VALUE;

       
        for(int num:nums){
            if(num>=max){
                secondmax=max;
                max=num;
            }
            else if(num>secondmax){
                secondmax=num;
            }
            if(num<=min){
                secmin=min;
                min=num;
            }
            else if(num<secmin){
                secmin=num;
            }
        }
        long o1=max*secondmax*100000;
        long o2=min*secmin*100000;
        long o3=min*max*-100000;
        long o4=min*max*100000;
        return Math.max(Math.max(o1,o2),Math.max(o3,o4));
        
    }
}