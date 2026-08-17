package Composite;

import java.time.LocalDateTime;
import java.util.*;

class Message {
    String SenderName;
    String text;
    LocalDateTime timestamp;

    Message(String SenderName, String text, LocalDateTime timestamp) {
        this.SenderName = SenderName;
        this.text = text;
        this.timestamp = timestamp;
    }

    public void display() {
        System.out.println(SenderName);
        System.out.println(text);
        System.out.println(timestamp);

    }

}

public class Conversion {
    String title;
    List<Message> l = new ArrayList<Message>();

    Conversion(String title) {
        this.title = title;
        
    }

    public void sendMessage(String SenderName, String text) {
        Message m = new Message(SenderName, text, LocalDateTime.now());

        l.add(m);
    }

     public void  printHistory(){
        for(int i=0;i<l.size();i++){
            l.get(i).display();

        }

        }

}
