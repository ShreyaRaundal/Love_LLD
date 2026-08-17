class StudentF{
    String name;
    int age;

    void SetStudent(String name ,int age){
       this.name=name;
       this.age=age;
    }

}

public class Learn{

    public static void main(String[] args){

        StudentF s=new StudentF();
        s.name="shreya";
        s.age=23;
        System.out.println(s.name + s.age);



        
    }
}
