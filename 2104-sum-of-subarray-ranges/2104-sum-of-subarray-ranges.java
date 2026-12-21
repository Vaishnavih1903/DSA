class Solution {
    int [] nsl(int[]nums,int n){
        int[]result=new int[n];
        Stack<Integer>s=new Stack<>();
        for(int i=0;i<n;i++){
            while(!s.isEmpty() && nums[s.peek()]>nums[i]){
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
    int [] nsr(int[]nums,int n){
        int[]result=new int[n];
        Stack<Integer>s=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && nums[s.peek()]>=nums[i]){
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
    int [] ngl(int[]nums,int n){
        int[]result=new int[n];
        Stack<Integer>s=new Stack<>();
        for(int i=0;i<n;i++){
            while(!s.isEmpty() && nums[s.peek()]<nums[i]){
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
    int [] ngr(int[]nums,int n){
        int[]result=new int[n];
        Stack<Integer>s=new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && nums[s.peek()]<=nums[i]){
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
    long minsum(int[]nums,int n){
        int[]nsl=nsl(nums,n);
        int[]nsr=nsr(nums,n);
        long sum=0;
        for(int i=0;i<n;i++){
            long left=i-nsl[i];
            long right=nsr[i]-i;
            sum+=(long) nums[i]*left*right;
        }
        return sum;
    }
    long maxsum(int[]nums,int n){
        int[]ngl=ngl(nums,n);
        int[]ngr=ngr(nums,n);
        long sum=0;
        for(int i=0;i<n;i++){
            long left=i-ngl[i];
            long right=ngr[i]-i;
            sum+=(long) nums[i]*left*right;
        }
        return sum;
    }
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        return maxsum(nums,n)-minsum(nums,n);
    }
}