package Methods;

public class Cude {
    public static int cube(int num){
        return num*num*num;
    }

    public static int volumeOfCube(int side){
        return cube(side);

    }
    public static void main(String[] args){
        cube(45);
        volumeOfCube(3);
    }
    
}
