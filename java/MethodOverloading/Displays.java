package MethodOverloading;

public class Displays {

    public static String display(String name){
        return name;

    }
    public static double display(double salary){
        return salary;
    }
    public static void main(String[] args){
        System.out.println(display("shreya"));
        System.out.println(display(50000.0));
        
    }
    
}
