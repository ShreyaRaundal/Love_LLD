public interface Formatter {
    void format(String message);
}

class PlainFormatter implements Formatter {
    public void format(String message) {
        System.out.println(message);
    }

}

class JSONFormater implements Formatter {
    public void format(String message) {
        System.out.println("{logs:" + message + "}");
    }
}

class ShreyaFormatter implements Formatter{
    public void format(String message){
        System.out.println("shreya");
    }
}

class Logger {
     Formatter formatter;

     void setFormatter(Formatter formater){
        this.formatter=formater;

     }

     Formatter getFormatter(){
        return formatter;
     }

     void logger(String message){
        formatter.format(message);

     }

    
        




}