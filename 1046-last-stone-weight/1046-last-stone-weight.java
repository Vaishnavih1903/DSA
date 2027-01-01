class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int num:stones){
            pq.offer(num);
        }

        while(pq.size()>1){
            int first=pq.poll();
            int second=pq.poll();
            if(first!=second){
                pq.offer(first-second);
            }
        }

        if(pq.isEmpty()){
            return 0;
        }
        return pq.poll();

    }
}