package Methods;

public class Vote {
    public static void vote(int age){
        if(age>=18){
            System.out.println("Eligible");
        }else {
            System.out.println("Not Eligible");
        }
    }

    public static void main(String[] args){
        vote(59);
    }
    
}
