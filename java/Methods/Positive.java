package Methods;

public class Positive {
    public static boolean isPositive(int num){
        if(num>0){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args){
        System.out.println(isPositive(29));
        System.out.println(isPositive(-56));

    }
    
}
