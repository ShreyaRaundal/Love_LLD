class Mario{

    void ability(){
        System.out.println("run and jump");
    }
}

class FireMario extends Mario{
    @Override
    void ability(){
        System.out.println("Mario run ,jump ,fireball");   
    
    }
}

class FlyMario extends Mario{
    @Override
    void ability(){
        System.out.println("Mario run ,jump ,fireball,fly");   
    
    }
}
class FireFlyMario extends Mario{
    @Override
    void ability(){
        System.out.println("Mario run ,jump ,fireball fly,firefly");   
    
    }
}
 
class MainMario1{
    public static void main(String[] args) {
         Mario m1 = new Mario();
        m1.ability();
         Mario m2= new FireMario();
        m2.ability();
        Mario m3 = new FlyMario();
        m3.ability();
         Mario m4= new FireFlyMario();
        m4.ability();
        
    }

   

}