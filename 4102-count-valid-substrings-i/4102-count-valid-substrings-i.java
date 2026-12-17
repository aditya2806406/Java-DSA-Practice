class Solution {
    public long countValidSubstrings(String s) {
        long n=s.length();
        long total=(n*(n+1))/2;
        int i=2;
        long first=-1;
        long notneeded=0;
        while(i<s.length()){
            if(s.charAt(i-2)=='a' && s.charAt(i-1)=='b' && s.charAt(i)=='c'){
                first=i-2;
               
                
            }
            notneeded=notneeded+first+1;
            i++;
        }
        total-=notneeded;
        return total;
    }
}