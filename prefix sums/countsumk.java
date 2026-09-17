import java.util.*;

public class countsumk {
    public static int countsumki(int[] arr,int k){
        int prefix=0;
        int count=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for(int num:arr){
            prefix+=num;
            if(map.containsKey(prefix-k)){
                count+=map.get(prefix-k);
            }
            map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
        return count;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int k=sc.nextInt();
        int[] arr={1,2,1,2,1,3};
        System.out.println(countsumki(arr, k));

    }
    
}
