import java.util.*;
public class ArrayRotate {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int r=sc.nextInt();
        int c=sc.nextInt();
        int[][] arr=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                arr[i][j]=sc.nextInt();
                
            }
        }
        
         /* for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
                
            }
            System.out.println();
        }*/
        
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr[0].length;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        
         System.out.println("After Transpose");
          for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
                
            }
            System.out.println();
        }
        System.out.println("After Rotate");
        int left=0;
        int right=arr[0].length-1;
        for(int[] row: arr){
            if(row[left]<row[right]){
                int temp=row[left];
                row[left]=row[right];
                row[right]=temp;
            }
        }
             
          for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]+" ");
                
            }
            System.out.println();
        }
        
        
        
    }
}