package LLD.design_patterns.SOLIDPrinciples.OCP.good_code;

public class DebitCard implements PaymentMethod {

    @Override
    public void pay(double amount) {
        
        System.out.println("Making payment using DebitCard "+amount);
    }
    
}
