import java.util.ArrayList;
import java.util.List;

// Subject
interface Observation {
    void subscribe(Observer observer);
    void unsubscribe(Observer observer);
    void notifyObservation();
}

// Observer
interface Observer {
    void update();
}

// Abstract Subject
abstract class AbstractObservation implements Observation {

    protected List<Observer> observers = new ArrayList<>();

    @Override
    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservation() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
}

// Abstract Observer
abstract class AbstractObserver implements Observer {

    protected String name;

    public AbstractObserver(String name) {
        this.name = name;
    }
}

// Concrete Subject
class YouTubeChannel extends AbstractObservation {

    public void uploadVideo(String video) {

        System.out.println("New video: " + video);

        notifyObservation();
    }
}

// Concrete Observer
class Subscriber extends AbstractObserver {

    public Subscriber(String name) {
        super(name);
    }

    @Override
    public void update() {
        System.out.println(name + " received notification");
    }
}

// Main
public class YoutubeMain {

    public static void main(String[] args) {

        YouTubeChannel channel = new YouTubeChannel();

        Observer rahul = new Subscriber("Rahul");
        Observer amit = new Subscriber("Amit");

        channel.subscribe(rahul);
        channel.subscribe(amit);

        channel.uploadVideo("Observer Pattern");
    }
}