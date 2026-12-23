class Solution {
    public static class Integer implements Comparable<Integer>{
        int num;
        public Integer(int num){
            this.num=num;
        }
        public int compareTo(Integer n2){
           return this.num-n2.num;
        }
    }
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer>pq=new PriorityQueue<>(Comparator.reverseOrder());
        for(int i=0;i<nums.length;i++){
            pq.add(new Integer(nums[i]));
        }
        int i=0;
        while(i<k-1){
            pq.remove();
            i++;
        }

        return pq.peek().num;
        
    }
}