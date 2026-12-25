package methods;

import java.util.Scanner;

public class Question1 {
    static double calculatediscount(double price, double discount){
       
       double discount1 = (price*discount)/100;
        return price-discount1;
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your prices:");
        int n = sc.nextInt();
        

        double final_prices = calculatediscount(n, 17);
        System.out.println( "final Prices: "+final_prices);
    }
    
}
