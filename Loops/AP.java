package Loops;

import java.util.Scanner;

public class AP {
    public static void main(String[] args) {
        System.out.print("enter number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Display this AP -  4, 7, 10, 13... "n" terms

        for(int i=4; i<=3*n+1; i+=3)
            System.out.print(i+",");

    }

    
}
