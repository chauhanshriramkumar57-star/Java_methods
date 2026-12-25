package methods.Types_of_Methods_based_on_Parameters_and_Return_Value;

public class NoParameter_returnValue {
    static int add(){ //here written int because return data type; 
        int a=10, b=4;
        return a+b;
    }
    public static void main(String[] args) {
        
        int result = add();
        System.out.println(result);
    }
}
