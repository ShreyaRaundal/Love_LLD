import java.util.ArrayList;
class TemperatureSensor{
    private ArrayList<Integer> readings;


    TemperatureSensor(){
        this.readings=new ArrayList<Integer>();
    }

    void addReading(int value){
        if(value>=-50 && value<=150){
            readings.add(value);
        }
    }

    int  getAverage(){
        int sum=0;
        for(int read:readings){
            sum+=read;
        }
        return sum/readings.size();
    }

    int getReadingCount(){
        return readings.size();
    }

     ArrayList<Integer> getReadings(){
        ArrayList<Integer> copy=(ArrayList<Integer>) readings.clone();
        return copy;

    }

}