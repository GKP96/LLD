package LLD.design_patterns.BehaviouralPatterns.observer;

import java.util.ArrayList;
import java.util.List;

// subject
interface WeatherStation {

    void addObserver(Device device);// It will take object of observer and insert in list
    void removeObserver(Device device);
    void notifyAllDevices();
}

class WeatherStationImpl implements WeatherStation{


    List<Device> observers;
    double temp;


    public WeatherStationImpl(){
        observers = new ArrayList<>();
    }

    public void setTemperature(double temp){
        this.temp = temp;
        notifyAllDevices();
    }

    @Override
    public void addObserver(Device device) {
       observers.add(device);
    }

    @Override
    public void removeObserver(Device device) {
        observers.remove(device);
    }

    @Override
    public void notifyAllDevices() {
         
        for(Device item:observers){
            item.update(temp);
        }
    }

}
// observer
interface Device{
    void update(double temp);
}

class Mobile implements Device{

    @Override
    public void update(double temp) {
       System.out.println("The current temp is "+ temp);
    }
    
}
class LedScreen implements Device{

    @Override
    public void update(double temp) {
       System.out.println("The current temp is "+ temp);
    }
    
}


public class Observer {
    
    public static void main(String[] args) {
        WeatherStationImpl weatherStation = new WeatherStationImpl();
        Device device = new Mobile();
        Device device1 = new LedScreen();
        weatherStation.addObserver(device);
        weatherStation.addObserver(device1);
        weatherStation.setTemperature(25);
        weatherStation.removeObserver(device);
        weatherStation.setTemperature(24);
    }
}
