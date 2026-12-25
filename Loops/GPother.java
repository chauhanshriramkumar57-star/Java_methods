package Loops;

import java.util.Scanner;

public class GPother {
    public static void main(String[] args) {
        System.out.print("enter nth term:");
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    //  3, 12, 48.....
    int a =3;
    for(int i=1; i<=n; i++){
        System.out.print(a+",");
        a *= 4;
    }

    }
    
}
