package LLD.design_patterns.BehaviouralPatterns.state_pattern.solution;

public class Cycling implements TransportationMode {

    @Override
    public int getETA() {
        System.out.println("Calculating ETA (Cycling)");
        return 5;  // Example ETA for cycling
    }

    @Override
    public String getDirection() {
        return "Directions for cycling";
    }

}
