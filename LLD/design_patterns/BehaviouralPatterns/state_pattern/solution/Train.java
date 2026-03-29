package LLD.design_patterns.BehaviouralPatterns.state_pattern.solution;

public class Train implements TransportationMode {
    @Override
    public int getETA() {
        System.out.println("Calculating ETA (Train)");
        return 7;  // Example ETA for train
    }

    @Override
    public String getDirection() {
        return "Directions for train route";
    }
}
