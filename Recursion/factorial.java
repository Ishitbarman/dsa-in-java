package Recursion;

public class factorial {
    public static int factor(int n){
        if(n == 0){
            return 1;
        }
        int fact = n * factor(n-1);
        return fact;
    }
    public static void main(String args[]){
        int n=5;
        System.out.println(factor(n));
    }
}
