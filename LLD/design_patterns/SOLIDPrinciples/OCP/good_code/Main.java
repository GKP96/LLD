package LLD.design_patterns.SOLIDPrinciples.OCP.good_code;

public class Main {
    public static void main(String[] args) {
        
        PaymentMethod paymentMethod = new CreditCard();
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment(paymentMethod, 200);

        // upi
        PaymentMethod paymentMethod2 = new UPI();
        paymentProcessor.processPayment(paymentMethod2, 120);

    }
}
