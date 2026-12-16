class Solution {
    public int numberOfSubstrings(String s) {
        int count=0;
        int i=0;
        int[] frequency=new int[3];
        for(int j=0;j<s.length();j++){
           frequency[s.charAt(j)-'a']++;
           while(frequency[0]>0 && frequency[1]>0 && frequency[2]>0){
            count+=s.length()-j;
            frequency[s.charAt(i)-'a']--;
             i++;
           }
             
        }
        return count;
    }
}