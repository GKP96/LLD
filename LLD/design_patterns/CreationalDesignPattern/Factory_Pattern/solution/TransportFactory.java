package LLD.design_patterns.CreationalDesignPattern.Factory_Pattern.solution;

public class TransportFactory {
    
    public static Transport createTranport(String type){

        switch (type.toLowerCase()) {
            case "car":
                return new Car();
            case "bike":
            return new Bike();
            case "truck":
            return new Truck();
            default:
                throw new IllegalArgumentException("Unsupported transport type");
        }
    }
}
