class Solution {
    public static int majorityElement(int[] nums) {
        int frequency=0;
        int majority=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
               map.put(nums[i],
                        map.get(nums[i]) + 1);
            }else{
                map.put(nums[i],1);
            }
        }
       
        for(int i=0;i<nums.length;i++){
            if(map.get(nums[i])>(nums.length-1)/2){
              majority =nums[i];
            }
        } 
        return majority;
        
    }
    public static void main(String[] args){
        int[] nums={2,5,6,2,3,3,5,78,1,5};
        System.out.println(majorityElement(nums));
    }
}