package Methods;

public class OneMethodCallAnotherMethod {
    public static int square(int num){

        return num*num;

    }

    public static int doubleSquare(int num){
        return square(num)*square(num);

    }

    public static void main(String[] args){
        System.out.println(doubleSquare(5));
        

    }
    
}
