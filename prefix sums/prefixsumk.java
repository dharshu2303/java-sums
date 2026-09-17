import java.util.*;
public class prefixsumk{
    public static int prefixsum(int[] arr,int left,int right){
        int sum=0;
        int[] prefix=new int[arr.length+1];
        for(int i=0;i<arr.length;i++){
            prefix[i+1]=prefix[i]+arr[i];
        }
        
        sum=prefix[right+1]-prefix[left];
        return sum;
}
public static void main(String[] args) {
    int[] arr={2,3,5,7,9,0,8};
    Scanner sc=new Scanner(System.in);
    int left=sc.nextInt();
    int right=sc.nextInt();
    System.out.println(prefixsum(arr, left, right));
}

}

