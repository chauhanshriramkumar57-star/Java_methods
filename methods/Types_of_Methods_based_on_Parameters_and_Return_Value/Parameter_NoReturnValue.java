package methods.Types_of_Methods_based_on_Parameters_and_Return_Value;

public class Parameter_NoReturnValue {

    static void add (int a, int b, int c){
        System.out.println(a+b+c);
    }
    
    public static void main(String[] args) {
        add(10,20,23);
        add(30,30,45);
        add(3,4,5);
    }
}
