import javax.swing.text.html.HTMLDocument.HTMLReader.SpecialAction;

interface Color{
    void applycolor();
}


class RedColor implements Color{

    public void applycolor(){
        System.out.println("this is red color");
    }
}

class BlueColor implements Color{
    public void applycolor(){
        System.out.println("this is blue color");
    }
}

class GreenColor implements Color{
    public void applycolor(){
        System.out.println("this is green color");
    }
}

abstract class Shape{
    protected Color color;

    public Shape(Color color){
        this.color=color;

    }
    abstract void draw();
}

class Circle extends Shape{
    public Circle(Color color){
        super(color);
    }

    void draw(){
        System.out.println("Draw a circle");
        color.applycolor();

    }

}

class Square extends Shape{
    public Square(Color color){
        super(color);
    }


    void draw(){
        System.out.println("this is squae shape");
        color.applycolor();
    }
}

class Shapedto{
    public static void main(String[] args) {
        Color Red=new RedColor();
        Color Blue =new BlueColor();
        Color Green =new GreenColor();

        Shape redCircle=new Circle(Green);
        Shape blueCircle =new Circle(Red);

        Shape greenSquare=new Circle(Green);
        Shape blueSquare =new Circle(Blue);

        redCircle.draw();
        blueCircle.draw();

        greenSquare.draw();
        blueCircle.draw();
    }
}