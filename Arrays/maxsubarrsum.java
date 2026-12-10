
public class maxsubarrsum {
// Approach 1: Brute Force   
 //     public static void maxsubarrsums(int arr[]){
 //         int sum = 0;
 //         int maxsum = Integer.MIN_VALUE;
 //         int minsum = Integer.MAX_VALUE; 
 //         for(int i=0;i<arr.length;i++){
 //             int start = i;
 //             for(int j= i;j<arr.length;j++){
 //                 int end = j;
 //                 for(int k= start;k<=end;k++){
 //                     System.out.print(arr[k]+" ");
 //                     sum+=arr[k];
 //                 }
 //                 System.out.println("\nSum is : " +sum);
 //                 if(sum>maxsum){
 //                     maxsum=sum;
 //                 }
 //                 if(minsum>sum){
 //                     minsum=sum;
 //                 }
 //                 sum = 0;
 //             }
 //             System.out.println();
 //         }
 //         System.out.println("Maximum subarray sum is  : " + maxsum);
 //         System.out.println("Minimum subarray sum is  : " + minsum);
 //     }

// Approach 2: Prefix Sum
    // public static void maxsubarrsums(int arr[]){
    //     int sum = 0;
    //     int maxsum = Integer.MIN_VALUE;
    //     int prefixsum[] = new int[arr.length];

    //     // Calculate Prefix Sum Array
    //     prefixsum[0] = arr[0];
    //     for(int i=1;i<arr.length;i++){
    //         prefixsum[i]=prefixsum[i-1]+arr[i];
    //     }
    //     for(int i=0;i<arr.length;i++){
    //         int start = i;
    //         for(int j= i;j<arr.length;j++){
    //             int end = j;

    //             sum = (start == 0)? prefixsum[end] : 
    //             prefixsum[end] - prefixsum[start - 1];

    //             if(sum>maxsum){
    //                 maxsum=sum;
    //             }
    //             sum = 0;
    //          }
    //          System.out.println();
    //      }
    //      System.out.println("Maximum subarray sum is : " + maxsum);
    // }

// Approach 3: Kadane's Algorithm
   public static void maxsubarrsums(int arr[]){
    int sum = 0;
    int maxsum = Integer.MIN_VALUE;

    for(int i = 0;i<arr.length;i++){
        sum+=arr[i];
        if(sum < 0){
            sum = 0;
        }
        maxsum = Math.max(sum, maxsum);
    }
    System.out.println("Maximum subarray sum is : " + maxsum);

   }
    public static void main(String Args[]){
        int arr[] = {1,-2,6,-1,3};
        maxsubarrsums(arr);
    }
}
