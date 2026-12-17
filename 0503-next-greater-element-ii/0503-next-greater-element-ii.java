class Solution {
    public static int[] nextGreaterElements(int[] nums) {
        int[] nxt=new int[nums.length];
        int n=nums.length;
        Stack<Integer>s=new Stack<>();
        for(int i = 2 * n - 1; i >= 0; i--){
            while(!s.isEmpty() && s.peek()<=nums[i%n]){
                s.pop();
            }
            if(i<n){
            if(s.isEmpty()){
                nxt[i]=-1;

            }else{
                nxt[i]=s.peek();
            }
            }
            s.push(nums[i%n]);
        }      
        return nxt;  
    }
    public static void main(String[] args){
        int[] nums={2,4,6,7,1};
        nextGreaterElements(nums);
        

    }
}