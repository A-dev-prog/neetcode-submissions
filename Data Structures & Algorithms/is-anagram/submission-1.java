class Solution {
    public boolean isAnagram(String s, String t) {

        Map<Character,Integer> countMap = new HashMap<>();
       
       if(s.length() != t.length()) return false;

       char str1 [] = s.toCharArray();
       for(char c : str1){
       countMap.put(c,countMap.getOrDefault(c,0) + 1);
       }

        char str2 [] = t.toCharArray();
       for(char c : str2){
       int currentCount = countMap.getOrDefault(c,0);
       if(currentCount == 0){
            return false;
        }
        countMap.put(c,currentCount -1);
       }
       
        return true;

    }
}
