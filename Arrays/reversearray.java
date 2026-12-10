import java.util.*;

public class reversearray {
    public static void reverse(int arr[]){
        int first = 0;
        int last = arr.length - 1;
        while(first<=last){
            int temp ;
            temp = arr[first];
            arr[first] = arr[last];
            arr[last] = temp;
            first++;
            last--;
        }
    }
    public static void main(String args[]){
        int arr[] = {2,4,6,8,10};
        System.out.println("Original array: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        reverse(arr);
        System.out.println("\n Reversed array: ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\n");
    }

}
