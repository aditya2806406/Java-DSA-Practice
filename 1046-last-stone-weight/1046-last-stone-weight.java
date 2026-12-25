class Solution {
    static class Integer implements Comparable<Integer>{
        int num;
        public Integer(int num){
            this.num=num;
        }
        public int compareTo(Integer n2){
            return this.num-n2.num;
        }
    }
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Comparator.reverseOrder());
        for(int i=0;i<stones.length;i++){
            pq.add(new Integer(stones[i]));
        }        
       while(pq.size()>1)    {
        Integer x1 =pq.remove();
        Integer y1=pq.remove();
        if(x1.num!=y1.num){
             pq.add(new Integer(x1.num-y1.num));
        
        }
       }
       if(pq.size()==1){
        return pq.peek().num;

       }else{
        return 0;
       }
    
}}