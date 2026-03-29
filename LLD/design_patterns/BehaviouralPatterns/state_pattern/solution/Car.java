package LLD.design_patterns.BehaviouralPatterns.state_pattern.solution;


public class Car implements TransportationMode {
    @Override
    public int getETA() {
        System.out.println("Calculating ETA (Car)");
        return 3;  // Example ETA for car
    }

    @Override
    public String getDirection() {
        return "Directions for driving";
    }
}