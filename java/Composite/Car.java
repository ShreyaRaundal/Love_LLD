package Composite;


class Engine{
    int horsepower;
    String type;

    Engine(int horsepower,String type){
        this.horsepower=horsepower;
        this.type=type;

    }

    public void ignite(){
        this.type="start";

    }

}

class Transmission{
    int gears;
    String type;

    Transmission(int gears,String type){
        this.gears=gears;
        this.type=type;

    }

    public void shiftUp(){
        if(gears<6){
            gears++;
        }
    }

    public void shiftDown(){
        if(gears>1){
            gears--;
        }
    }
}

class Chassis{
    String material;
    double weight;

    Chassis(String material,double weight){
        this.material=material;
        this.weight=weight;

    }
}
public class Car {
    Engine engine;
    Transmission transmission;
    Chassis chassis;

    public void start(){
        engine.ignite();

    }

    public void drive(){
        
    }

    
}
