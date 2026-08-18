/**
 *  
 */
interface Character {
    void ability();   
}


class Mario implements Character{
    public void ability(){
        System.out.println("Mario can run and jump");
    }
}

abstract class PowerDecorator implements Character{
    protected Character character;

    PowerDecorator(Character character){
        this.character=character;

    }

    @Override
    public void ability(){
        character.ability();
    }
}


abstract class FireDecorator implements Character{
    protected Character character;

    FireDecorator(Character character){
        this.character=character;

    }

    @Override
    public void ability(){
        character.ability();
    }


}

class FirePower extends PowerDecorator{

    FirePower(Character character){
        super.ability();
    }
    @Override
    void ability(){
        super.ability();
        System.out.println("Mario can throw firewall");
    }

}

class FlyPower extends PowerDecorator{

    FlyPower(Character character){
        super.ability();
    }
    @Override
    void ability(){
        super.ability();
        System.out.println("Mario can throw firewall");
    }

}

class SpeedPower extends PowerDecorator {

    SpeedPower(Character character) {
        super(character);
    }

    @Override
    public void ability() {

        super.ability();

        System.out.println("⚡ Mario can run very fast");
    }
}
public class MarioDecorator {
    public static void main(String[] args) {
        Character m=new Mario() ;
        m=new FirePower(m);
        m=new FlyPower(m);
        m=new SpeedPower(m);
        m.ability();
        
    }
    
}
