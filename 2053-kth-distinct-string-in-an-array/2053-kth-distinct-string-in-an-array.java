class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count=0;
        HashMap<String,Integer>map=new HashMap<>();
        for(String str:arr){
            map.put(str,map.getOrDefault(str,0)+1);
        }

        for(String str:arr){
            if(map.get(str)==1){
                count++;
            }
            if(count==k){
                return str;
            }
        }
        return "";



    }
}