class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>result=new ArrayList<>();
        boolean[] b=new boolean[101];
        for(int bulb:bulbs){
            b[bulb]=!b[bulb];

        }
        for(int i=1;i<=100;i++){
            if(b[i]){
                result.add(i);
            }
        }
        return result;
    }
}