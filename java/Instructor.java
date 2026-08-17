import java.util.*;

public class Instructor {
    String name;
    List<Course> c=new ArrayList<>();

    public Instructor(String name){
        this.name=name;
    }

    public void addCourse(Course course){
        this.c.add(course);

    }
}

class Course{
    String title;
    Instructor instructor;
    List<Student> i=new ArrayList<>();
    
    public Course(String title){
        this.title=title;
    }

    public void enrolledStudent(Student student){
        this.i.add(student);
    }
    public void setInstructor(Instructor instructor){
        this.instructor=instructor;
    }
    public Instructor getInstructorName(){
        return this.instructor;

    }


}

class Student{
    String name;
    Course course;

    public Student(String name){
        this.name=name;
    }

    public String  getInstructorName() {
        return this.course.instructor.name;

    }

    public static void main(String[] args){
        Instructor i=new Instructor("shreya");

        Course c=new Course("lld");
        Course c2=new Course("dsa");

       

        
        i.addCourse(c2);
        c.setInstructor(i);
        i.addCourse(c);
        c.setInstructor(i);
        c2.setInstructor(i);


        Student s1=new Student("shubham");
        c.enrolledStudent(s1);

        s1.course=c;
        System.out.println(s1.getInstructorName());
        

        System.out.println(c.getInstructorName().name);
        System.out.println(c2.getInstructorName().name);

        

        
    }
}