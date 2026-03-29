package LLD.design_patterns.BehaviouralPatterns.state_pattern.solution;

public class WithStatePattern {
    

    public static void main(String[] args) {
        

        DirectionService service = new DirectionService();
        service.setTransportationMode(new Cycling());

        System.out.println("ETA: " + service.findETA());
        System.out.println("Direction: " + service.findDirection());
    }
}
