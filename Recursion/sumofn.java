package Recursion;

public class sumofn {
    public static int sumOfN(int n){
        if(n == 0){
            return 0;
        }
        int sum = n + sumOfN(n-1);
        return sum;
    }
    public static void main(String args[]){
        int n=10;
        System.out.println(sumOfN(n));
    }
}
