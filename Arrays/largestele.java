import java.util.*;

public class largestele {
    public static void largest(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        System.out.println(largest);
    }
    public static void main(String args[]){
        int arr[] = {1,2,6,3,5};
        System.out.println("The largest number is: ");
        largest(arr);
    }
}
