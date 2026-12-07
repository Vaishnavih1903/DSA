class Solution {
    public int minimumBuckets(String hamsters) {
        int n=hamsters.length();
        char[]harr=hamsters.toCharArray();
        int count=0;
        for(int i=0;i<n;i++){
            if(harr[i]=='H'){
            if(i>0 && harr[i-1]=='B'){
                continue;
            }
            else if(i+1<n && harr[i+1]=='.'){
                harr[i+1]='B';
                count++;

            }
            else if(i>0 && harr[i-1]=='.'){
                harr[i-1]='B';
                count++;
            }
            else{
                return -1;
            }
            }
        }
        return count;
    }
}