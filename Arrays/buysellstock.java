import java.util.*;

public class buysellstock {
    public static void buysellstocks(int prices[]){
        int diff = 0;
        int k = 0;
        int n = prices.length;
        int tp = (n*(n-1))/2;
        int possibleprofit[] = new int[tp];
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                diff = prices[j]-prices[i];
                possibleprofit[k++] = diff;
                diff = 0;
            }
        }
        System.out.println("The possible profits and losses are : ");
        System.out.print("{");
        for(int i=0;i<possibleprofit.length;i++){
            System.out.print(possibleprofit[i]+" ,");
        }
        System.out.print("} \n");
        int highestprofit = Integer.MIN_VALUE;
        for(int i=0;i<possibleprofit.length;i++){
            if(possibleprofit[i]>highestprofit){
                highestprofit = possibleprofit[i];
            }
        }
        System.out.println("The maximum profit can be earned is : "+highestprofit);
    }
    public static void main(String args[]){
        int prices[] = {7,1,5,3,6,4};
        buysellstocks(prices);
    }
}
