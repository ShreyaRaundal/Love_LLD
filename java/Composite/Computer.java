package Composite;

class CPU{
    String name;
    int count;

    public CPU(String name,int count){
        this.name=name;
        this.count=count;
    }

    public void describe(){
        System.out.println("CPU Name: "+name);
        System.out.println("Model count: "+count);
    }
}

class RAM{
    int size;

    public RAM(int size){
        this.size=size;
    }

    public void describe(){
        System.out.println("Size : "+size);
    }

}

class HardDrive{
    int capacity;

    public HardDrive(int capacity){
        this.capacity=capacity;
    }

    public void describe(){
        System.out.println("Capacity :"+capacity);

    }

}


public class Computer {
    CPU cpu;
    RAM ram;
    HardDrive hardrive;


    public Computer(CPU cpu,RAM ram,HardDrive hardrive){
        this.cpu=cpu;
        this.ram=ram;
        this.hardrive=hardrive;

    }

    public void describeSpecs(){
        cpu.describe();
        ram.describe();
        hardrive.describe();
    }


    public static void main(String[] args){

        Computer c=new Computer(new CPU("mac",4), new RAM(3),new HardDrive(24));

        c.describeSpecs();

    }
}