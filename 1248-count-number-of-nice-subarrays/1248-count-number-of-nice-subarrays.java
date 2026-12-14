class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k)-atMost(nums,k-1);
    }
    public static int atMost(int[] nums,int k){
        int i=0;
        int frequency=0;
        int count=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]%2!=0){
                frequency++;
            }
            while(frequency>k){
                if(nums[i]%2!=0){
                    frequency--;
                }
                i++;
            }
            count+=j-i+1;

        }
        return count;
    }


}
