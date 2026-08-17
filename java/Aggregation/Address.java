package Aggregation;

public class Address {
    String city;

    Address(String city){
        this.city=city;
    }
    
    void displayAddress(){
        System.out.println("City: "+city);
    }
}

class Student{
    String name;
    Address address;

    Student(String name,Address address){
        this.name=name;
        this.address=address;

    }

    void displayStudent(){
        System.out.println("Name :"+name);
        address.displayAddress();
    }

    public static  void main(String[] args){
        Address a=new Address("Pune");
        Student s1=new Student("Shreya",a);
        s1.displayStudent();

    }
}


