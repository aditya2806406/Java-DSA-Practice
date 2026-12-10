class Solution {
    public static boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;

        }
        HashMap<Character,Integer>mapS=new HashMap<>();
         for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
         if(mapS.containsKey(ch)){
           mapS.put(ch,mapS.get(ch) + 1);
         }else{
            mapS.put(ch, 1);
         }
         }
        for(int j=0;j<t.length();j++){
            char ch=t.charAt(j);
        if(mapS.containsKey(ch)){
          mapS.put(ch, mapS.get(ch) - 1);
          if(mapS.get(ch)==0){
            mapS.remove(ch);
          }  
        }if(mapS.isEmpty()){
            return true;
        }
           
         }
         return false;
         
    }
        
    
    public static void main(String[] args){
        String s="anagram";
        String t="nagaram";
        System.out.println(isAnagram(s,t));
    }

}