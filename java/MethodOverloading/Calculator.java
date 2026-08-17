package MethodOverloading;

public class Calculator {
    public static  int calculate(int side){
        return side*side;

    }

    public static  int calculate(int length,int breadth){
        return length*breadth;
    }

    public static void main(String[] args){
        System.out.println(calculate(5));
        System.out.println(calculate(4,6));
    }
    
}
