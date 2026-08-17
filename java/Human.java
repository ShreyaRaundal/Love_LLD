public class Human {
    String name;
    int weight;
    

    Human(String name,int weight){
        this.name=name;
        this.weight=weight;
    }

    public void display(){
        System.out.println("Name: "+name);
        System.out.println("weight: "+weight);
    }
    
}
