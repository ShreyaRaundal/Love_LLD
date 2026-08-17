package MethodOverloading;

public class Display {

    public static  String display(String name){
        return name;
    }

    public static int display(int age){
        return age;
    }
    public static void main(String[] args){


        System.out.println(display("Shreya"));
        System.out.println(display(45));
    }
    
}
