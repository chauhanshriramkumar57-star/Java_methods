package Loops;

import java.util.Scanner;

public class AP2ndMethod {
    public static void main(String[] args) {
        System.out.print("enter Nth terms");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // 2, 5, 8, ,11, 14, 17, 20....

        int a=2, d=3;

        for(int i=1; i<=n; i++){
            System.out.print(a+",");
            a += d;
        }
    }
    
}
