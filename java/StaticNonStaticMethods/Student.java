package StaticNonStaticMethods;

public class Student {
    String name;

    public void introduce(){
        System.out.println("My name is "+name);
    }

    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student();
        s1.name="shreya";
        s2.name="shubham";
        s1.introduce();
        s2.introduce();
    }
    
}
