import java.util.*;
public class subarray {
    public static void printsubarray(int arr[]){
        int ts = 0;
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            int start = i;
            for(int j= i;j<arr.length;j++){
                int end = j;
                for(int k= start;k<=end;k++){
                    System.out.print(arr[k]+" ");
                    sum+=arr[k];
                }
                System.out.println("\nSum is : "+sum);
                sum = 0;
                ts++;
            }
            System.out.println();
        }
        System.out.println("Total subarrays are : " + ts);
    }
    public static void main(String args[]){
        int arr[] = {2,4,6,8,10};
        System.out.println("All subarrays of the given array are :");
        printsubarray(arr);
    }
}
