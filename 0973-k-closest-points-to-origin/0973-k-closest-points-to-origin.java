class Solution {
    static class Integer implements Comparable<Integer>{
        int x1;
        int y1;
        public Integer(int x1,int y1){
            this.x1=x1;
            this.y1=y1;
        }
        public int compareTo(Integer p2){
            int d1=x1*x1+y1*y1;
            int d2=p2.x1*p2.x1+p2.y1*p2.y1;
            return d1-d2;
        }

    }
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Integer>pq=new PriorityQueue<>();
      for(int i=0;i<points.length;i++){
        pq.add(new Integer(points[i][0],points[i][1]));
       
      }
      int[][] ans=new int[k][2];
      for(int i=0;i<k;i++){
        Integer p=pq.remove();
        ans[i][0]=p.x1;
        ans[i][1]=p.y1;

      }
      return ans;

        
    }
}