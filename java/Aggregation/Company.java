package Aggregation;
import java.util.*;

class Employee{
    String name;
    String role;

    Employee(String name,String role){
        this.name=name;
        this.role=role;
    }


   void getTeamsNames(String name,String role){
    System.out.println("Name :"+name+"Role : "+role);
    }
}

class Team{
    String name;
    List<Employee> e=new ArrayList<Employee>();

    void  addMember(Employee employee){
        e.add(employee);
    }

    void dissolve(){
        e.clear();
    }



}

class Company {
    String name;
    List<Employee>e1=new ArrayList<>();
    List<Team> t1=new ArrayList<>();

    Company(String name){
        this.name=name;
    }

    void dissolveTeam(Team team){
        t1.remove(team);

    }

    public static void main(String[] args){
        Company c=new Company("Shreya");

        Employee e1=new Employee("Shreya","Developer");
        Employee e2=new Employee("Sam","Tester");

    


    }

    
}
