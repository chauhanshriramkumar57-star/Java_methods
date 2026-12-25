package Loops;

import java.util.Scanner;

public class PrintTable {
    public static void main(String[] args) {

          System.out.print("enter table number:");


        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
      
        for(int i=1; i<=10; i++){
            System.out.println(x+"X"+i+"="+x*i);
        }
    }
    
}
