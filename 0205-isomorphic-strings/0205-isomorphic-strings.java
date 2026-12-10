class Solution {
    public static boolean isIsomorphic(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Character>mapS=new HashMap<>();
         HashMap<Character,Character>mapT=new HashMap<>();
        
         
         for(int i=0;i<s.length();i++){
            char ch1=s.charAt(i);
            char ch2=t.charAt(i);
            if(mapS.containsKey(ch1)){
                if(mapS.get(ch1)!=(ch2)){
                    return false;
                }
            } else {
         
            if(mapT.containsKey(ch2)){
                return false;
            }
            
            mapS.put(ch1,ch2);
            mapT.put(ch2,ch1);
         }
        
         }
         
    
     return true;
    }
    public static void main(String[] args){
        String s="egg";
        String t="add";
        System.out.println(isIsomorphic(s,t));
    }
}