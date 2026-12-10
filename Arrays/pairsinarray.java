import java.util.*;
public class pairsinarray {
    public static void pairinarray(int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                System.out.print("("+arr[i]+","+arr[j]+") ");
            }
            System.out.println("\n");
        }
    }
    public static void main(String arrs[]){
        int arr[]={2,4,6,8,10};
        System.out.println("Pairs that can be formed in this array is :");
        pairinarray(arr);
    }
}
