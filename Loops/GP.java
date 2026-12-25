package Loops;

import java.util.Scanner;

public class GP {
    public static void main(String[] args) {
        System.out.print("Enter nth terms");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // 2, 4, 8, 16...
        int a = 1;
        for (int i = 1; i <= n; i++) {
            a *= 2;
            System.out.print(a + ",");

        }

    }

}
