class Solution {
    public int longestOnes(int[] nums, int k) {
        int i=0;
        int noZeroes=0;
        int max=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]==0){
                noZeroes++;

            }
            if(nums[j]==1){
                max=Math.max(max,j-i+1);
            }
            while(noZeroes>k){
                if(nums[i]==0){
                    noZeroes--;
                }
                i++;
            }
            max=Math.max(max,j-i+1);
        }
        return max;
        
    }
}