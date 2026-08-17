package Methods;

public class MultipleMethods {
    
    public static int square(int num){
        return num*num;
    }

    public static int cube(int num){
        return num*num*num;

    }
    public static void main(String[] args){
        int ans1=5;
        System.out.println("Square " + square(ans1));
        System.out.println("Cube " + cube(ans1));
    }
    
}
