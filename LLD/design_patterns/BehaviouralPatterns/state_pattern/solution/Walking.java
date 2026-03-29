package LLD.design_patterns.BehaviouralPatterns.state_pattern.solution;

public class Walking implements TransportationMode{
    @Override
    public int getETA() {
        System.out.println("Calculating ETA (Walking)");
        return 10;  // Example ETA for walking
    }

    @Override
    public String getDirection() {
        return "Directions for walking";
    }
}
