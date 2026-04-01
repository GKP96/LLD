package LLD.design_patterns.CreationalDesignPattern.Factory_Pattern.solution;

public class Client {
    

    public static void main(String[] args) {
        
        Transport transport = TransportFactory.createTranport("car");
        transport.deliver();
        transport = TransportFactory.createTranport("Bike");
        transport.deliver();
    }
}
