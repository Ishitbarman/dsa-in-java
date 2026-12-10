package Bitmanipulation;
import java.util.*;

public class oddeven {
    public static void oddevencheck(int n){
        int bitmask = 1;
        if ((n & bitmask) == 0){
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
    public static void main(String[] args) {
        oddevencheck(10);
    }
}