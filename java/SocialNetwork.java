import java.util.*;
class User {

    String name;
    List<User>followers;
    List<User>following;
    List<Message>message;

    public User(String name){
        this.name=name;
        this.followers=new ArrayList<>();
    }

    public void follow(User user){
        if(this==user){
            System.out.println("    Method not allow");

        }

        if(!following.contains(user)){
            following.add(user);
            user.followers.add(this);
        }
    }
  
}
class Message{
    User author;
    String content;
    String timeStamp;

    public Message(User author,String content,String timeStamp){
        this.author=author;
        this.content=content;
        this.timeStamp=timeStamp;
    }

    public  void sendMessage(String content,String timeStamp){
        this.content=content;
        this.timeStamp=timeStamp;


    }

}

public class SocialNetwork{
    public static void main(String[] args){
        User u1=new User("Shreya");
        User u2=new User("Shubham");
        User u3=new User("Snehal");

        u1.follow(u2);
        u1.follow(u3);
        u2.follow(u3);


        u1.sendMessage("Hello shubham","10:am");
        
    }

}