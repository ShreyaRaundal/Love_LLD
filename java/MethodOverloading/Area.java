package MethodOverloading;

public class Area {
    public static int area(int side){
        return side*side;
    }

    public static  int area(int length,int breath){
        return length*breath;
    }
    public static void main(String[] args){
        System.out.println(area(5));
        System.out.println(area(4,6));
    }
    
}
