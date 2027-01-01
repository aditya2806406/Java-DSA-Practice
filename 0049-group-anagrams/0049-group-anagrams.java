class Solution {
    public  static List<List<String>> groupAnagrams(String[] strs) {
          HashMap<String, List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            char[] arr=strs[i].toCharArray();
            Arrays.sort(arr);
            String key= new String(arr);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());

            }
            map.get(key).add(strs[i]);






        }
        return new ArrayList<>(map.values());
        
    }
    public static void main(String[] args){
      String[] strs = {
            "eat",
            "tea",
            "tan",
            "ate",
            "nat",
            "bat"
        };

        List<List<String>> result = groupAnagrams(strs);
         System.out.println(result);
    }

    }
