
import java.util.*;

public class Characterfrequency {
    public static void freq(String word){
        char[] arr=word.toCharArray();
        LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
        for(char ch:arr){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> e:map.entrySet()){
            System.out.println(e.getKey()+" "+e.getValue());
        }
    }

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        String word=sc.next();
        freq(word);


    }
}
