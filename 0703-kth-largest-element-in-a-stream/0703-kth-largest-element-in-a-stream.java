class KthLargest {
    static class Integer implements Comparable<Integer>{
        int num;
        public Integer(int num){
            this.num=num;
        }
        public int compareTo(Integer n2){
            return this.num-n2.num;
        }
    }
       int k;
       PriorityQueue<Integer>pq=new PriorityQueue<>();
    public  KthLargest(int k, int[] nums) {
        this.k=k;

        for(int i=0;i<nums.length;i++){
            pq.add(new Integer(nums[i]));
        }
       while(pq.size()>k){
        pq.remove();
       }
     
        
    }
    
    public int add(int val) {
       pq.add(new Integer(val));
          while(pq.size()>k){
        pq.remove();
       }
       return pq.peek().num;
      
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */