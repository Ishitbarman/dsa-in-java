import java.util.*;

public class binarysearch {
    public static void binary_search(int arr[], int key){
        int start = 0;
        int end = arr.length -1;
        while(start<=end){
            int mid = (start+end)/2;
            if(arr[mid]==key){
                System.out.println("Key found at index : " + mid);
                return;
            }else if(arr[mid]<key){
                start = mid+1;
            }else if(arr[mid]>key){
                end = mid-1;
            }
        }
        System.out.println("Key not found");
    }
    public static void main(String args[]){
        int arr[] = {2,4,6,8,10,12,14,16};
        int key = 20;
        binary_search(arr, key);
    }
}
