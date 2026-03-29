package LLD.design_patterns.BehaviouralPatterns.state_pattern.solution;

/*context class */
public class DirectionService {

    // store the state of current mode of tranportation
    private TransportationMode transportationMode;

    public void setTransportationMode(TransportationMode transportMode) {
        this.transportationMode = transportMode;
    }

    public int findETA() {
        return transportationMode.getETA();
    }

    public String findDirection() {
        return transportationMode.getDirection();
    }
}
