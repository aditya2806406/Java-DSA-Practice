class Solution {
    public static int lengthOfLongestSubstring(String s) {
         HashSet<Character> set = new HashSet<>();
           int longestLength=0;
           int left=0;
           int count=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            while(set.contains(ch)){
                set.remove(s.charAt(left));
                left++;
                count--;

                
            }
            set.add(ch);
            count++;
           longestLength=Math.max(longestLength,count);
            
            
        }
         return longestLength;
       
    }
    public static void main(String[] args){
        String s="abcabcbb";
        System.out.println(lengthOfLongestSubstring(s));
    }
}