class Solution {
    public int minDeletion(String s, int k) {
        int deletion=0;
        List<Integer>list=new ArrayList<>();
        int[]fr=new int[126];
        for(char ch:s.toCharArray()){
            fr[ch-'a']++;
        }
        for(int f:fr){
            if(f>0){
                list.add(f);
            }
        }
        int dis=list.size();
        Collections.sort(list);
        for(int f:list){
            if(dis<=k){
                break;
            }
            deletion+=f;
            dis--;
        }
        return deletion;
    }
}