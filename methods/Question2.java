package methods;

import java.util.Scanner;

public class Question2 {

    static int sumOfdigits(int  num){
       int sum = 0;
       while(num>0){
        int digit = num%10;
        sum = sum + digit;
        num = num/10;
       }
              return sum;


    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter N:");
        int  num = sc.nextInt();

        System.out.println(sumOfdigits(num));
    }
    
}
