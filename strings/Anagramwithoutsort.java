import java.util.*; 
class Anagramwithoutsort {
    public boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(char a:s.toCharArray()){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        for(char b:t.toCharArray()){
            map.put(b,map.getOrDefault(b,0)-1);
        }
        for(int count:map.values()){
            if(count!=0){
                return false;
            }
    
        }

        return true;
    }
}