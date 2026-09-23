import java.util.*;
public class vow{
    public static void freq(String word){
        char[] arr=word.toCharArray();
        int vowc=0;
        int cons=0;
        for(char ch:arr){
            if(ch=='a'|| ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                vowc++;
            }
            else{
                cons++;
            }
 
        }
               System.out.println("vow: "+vowc);
        System.out.println("cons: "+cons);

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String word=sc.next();
        word=word.toLowerCase();
        freq(word);
    }
}
