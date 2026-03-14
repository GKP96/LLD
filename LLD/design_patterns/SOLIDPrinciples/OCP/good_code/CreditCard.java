package LLD.design_patterns.SOLIDPrinciples.OCP.good_code;

public class CreditCard implements PaymentMethod {

    @Override
    public void pay(double amount) {
        // TODO Auto-generated method stub
        System.out.println("making payment via credit card "+amount);
    }
    
}
