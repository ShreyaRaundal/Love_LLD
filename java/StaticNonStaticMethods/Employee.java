package StaticNonStaticMethods;

public class Employee {
     static String company="Google";
     String name;

     public void display(){
        System.out.println("Employee :"+name);
        System.out.println("Company: "+company);
     }

     public static void main(String[]args){
        Employee e1=new Employee();
        Employee e2=new Employee();

        e1.name="Shreya";
        e2.name="Rahul";

        e1.display();
        e2.display();
     }

    
    
}
