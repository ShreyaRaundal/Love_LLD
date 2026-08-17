package Methods;

public class StringReturn {
    public static String getGrade(int marks){
        if(marks>=90){
            return "A";
        }else if(marks>=75){
            return "B";
        }else if(marks>=60){
            return "C";
        }else{
            return "Fail";
        }
    }
    public static void main(String[] args){
        System.out.println(getGrade(99));
        System.out.println(getGrade(80));
        System.out.println(getGrade(65));
        System.out.println(getGrade(40));

    }
    
}
