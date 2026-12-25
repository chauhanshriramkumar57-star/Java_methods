package methods.Types_of_Methods_based_on_Parameters_and_Return_Value;

import java.util.Scanner;

public class Parameter_ReturnValue {

    static int add( int a, int b){
        return a*b;
    }

    public static void main(String[] args) {

       Scanner sc = new Scanner(System.in);
       System.out.print("enter 1st Number:");
       int c = sc.nextInt();
       System.out.print("enter 2nd Number:");
       int d=sc.nextInt();
       int result= add(c, d);
        System.out.println(result);
        
    }
    
}
