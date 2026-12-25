package Loops;

public class Divisible {
    public static void main(String[] args) {
        System.out.println("all number Divisible by 5 and 3 .");

        for(int i=1; i<=100; i++){
            if(i%3==0 && i%5==0){
                System.out.println(i);
            }
        }
    }

    
}
