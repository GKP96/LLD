package LLD.design_patterns.CreationalDesignPattern.Factory_Pattern.problem;

public class Client {
    

    public static void main(String[] args) {
        
        Transport transport1 = new Car();
        transport1.deliver();

        // suppos here I want to deliver by using another tranpost then it will create problem
        // because for that I need to create another class.
    }
}
