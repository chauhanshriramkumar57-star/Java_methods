package Loops;

import java.util.Scanner;

public class someOfDigits {
    public static void main(String[] args) {
        System.out.println("enter n :");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
 
       int sum = 0;
       while(n!=0){
        int ld= n%10;
        n/=10;
        sum+=ld;

       }
       System.out.println(sum);
    }
    
}
