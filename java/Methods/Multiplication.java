package Methods;

public class Multiplication {

    public static int add(int a,int b){
        return a+b;
    }
    public static int multiply(int a,int b){
        return multiply(add(a,b),add(a,b));
    }

    public static void main(String[] args){
        add(2,4);
        multiply(3,7)

    }
}
