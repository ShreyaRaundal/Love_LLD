class Study{
    String name;
    
    void study(){
        System.out.println(name+"is Study");
    }
}

public class Main{
    public static void main(String[] args){
        Study s=new Study();
        
        s.name="Shreya";
        s.study();
        
    }
}