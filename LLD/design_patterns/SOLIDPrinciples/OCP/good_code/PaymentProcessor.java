package LLD.design_patterns.SOLIDPrinciples.OCP.good_code;

public class PaymentProcessor {
    
    public void processPayment(PaymentMethod paymentMethod, int amount){

        paymentMethod.pay(amount);

    }
}
