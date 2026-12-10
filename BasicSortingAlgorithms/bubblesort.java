package BasicSortingAlgorithms;

import java.util.*;
public class bubblesort {
    public static void bubblesorting(int arr[]){
        int n = arr.length;
        int temp;

        System.out.println("The unsorted array is: ");
        for(int i = 0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

        for(int turn=0;turn<n-2;turn++){
            for(int j=0;j<=n-2-turn;j++){
                if(arr[j]>arr[j+1]){
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        System.out.println();
        System.out.println("The sorted array is: ");
        for(int i = 0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String args[]){
            int arr[] = {5,4,1,3,2};
            bubblesorting(arr);
    }
}
