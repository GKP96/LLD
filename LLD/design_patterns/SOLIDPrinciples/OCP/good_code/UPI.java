package LLD.design_patterns.SOLIDPrinciples.OCP.good_code;

public class UPI implements PaymentMethod {

    @Override
    public void pay(double amount) {
        
        System.out.println("Making payment with UPI "+amount);
    }
    
}
