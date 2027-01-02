class Solution {
    public int secondHighest(String s) {
        List<Integer>list=new ArrayList<>();
        for(char ch:s.toCharArray()){
            if(Character.isDigit(ch)){
                if(!list.contains(ch-'0')){
                    list.add(ch-'0');
                }
            }
        }
        Collections.sort(list);
        if(list.size()<=1){
            return -1;
        }
        return list.get(list.size()-2);
    }
}