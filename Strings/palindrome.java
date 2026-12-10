package Strings;
import java.util.*;

public class palindrome{
    public static void palindromeCheck(String str){
        int n = str.length();
        for(int i=0;i < n/2;i++){
            if(str.charAt(i) != str.charAt(n-1-i)){
                System.out.println("Not a palindrome");
                return;
            }
        }
        System.out.println("Palindrome");
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        palindromeCheck(str.toLowerCase());
    }
}