package Bitmanipulation;

public class ithbit {
    //get ith bit
    public static void getithbith(int n , int i){
        int bitmask = 1 << i;
        if((n & bitmask) == 0){
            System.out.println("0");
        }else{
            System.out.println("1");
        }
    }
    //set ith bit
    public static int setithbit(int n , int i){
        int bitmask = 1 << i;
        return n | bitmask;
    }
    // clear ith bit
    public static int clearithbit(int n , int i){
        int bitmask = ~(1 << i);
        return n & bitmask;
    }
    //update ith bit
    public static int updateithbit(int n , int i , int newbit){
        if(newbit == 0){
            return clearithbit(n, i);
        }else{
            return setithbit(n, i);
        }
    }
    //clear last i bits 
    public static int clearIbits(int n , int i){
        int bitmask = (~0) << i;
        return n & bitmask;
    }
    //clear bits in range
    public static int clearbitsinrange(int n , int i , int j){
        int a = ((~0) << (j+1));
        int b = ((1<<i) - 1);
        int bitmask = a | b;
        return n & bitmask;
    }
    public static void main(String[] args) {
        System.out.println(setithbit(10, 2));
        System.out.println(clearithbit(10, 1));
        System.out.println(updateithbit(10, 1, 1));
        System.out.println(clearIbits(15, 2));
        System.out.println(clearbitsinrange(31, 1, 3));
    }
}
