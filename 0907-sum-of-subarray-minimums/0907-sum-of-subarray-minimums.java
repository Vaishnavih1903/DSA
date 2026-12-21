class Solution {
    int[] nsl(int[]nums,int n){
        int[]result=new int[n];
        Stack<Integer>s=new Stack<>();
        for(int i=0;i<n;i++){
            while(!s.isEmpty()&& nums[s.peek()]>nums[i]){
                s.pop();
            }
            if(s.isEmpty()){
                result[i]=-1;
            }else{
                result[i]=s.peek();
            }
            s.push(i);
        }
        return result;
    }
    int[] nsr(int[]nums,int n){
        int[]result=new int[n];
        Stack<Integer>s=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty()&& nums[s.peek()]>=nums[i]){
                s.pop();
            }
            if(s.isEmpty()){
                result[i]=n;
            }else{
                result[i]=s.peek();
            }
            s.push(i);
        }
        return result;
    }
    int minsum(int[]nums,int n){
        int[]nsl=nsl(nums,n);
        int[]nsr=nsr(nums,n);
         int mod = 1000000007;
        long sum=0;
        for(int i=0;i<n;i++){
            long left=i-nsl[i];
            long right=nsr[i]-i;
           long contri=(long) nums[i]*left*right;
           sum=(sum+contri)%mod;
        }
        return (int)sum;
    }
    public int sumSubarrayMins(int[] arr) {
        return minsum(arr,arr.length);
    }
}