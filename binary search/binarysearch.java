import java.util.*;
public class binarysearch {
    public static int binarysearch(int[] arr,int target){
        int left=0;
        int right=arr.length-1;
        int mid=0;
        while(left<=right){
            mid=left+(right-left)/2;
            if(arr[mid]==target){
                return mid;
            }
            else if(arr[mid]<target){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return mid;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int target=sc.nextInt();
        int[] arr={10,20,30,50,60,70};
        System.out.println(binarysearch(arr, target));
    }
    
}
