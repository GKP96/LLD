package LLD.design_patterns.BehaviouralPatterns.strategy;

interface PaymentStrategy {

    void processPayment();
}

class PaymentService {

    PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy PaymentStrategy) {
        this.paymentStrategy = PaymentStrategy;
    }

    public void pay() {
        paymentStrategy.processPayment();
    }

}

class CreditCard implements PaymentStrategy {

    @Override
    public void processPayment() {

        System.out.println("Making payment via Credit Card");
    }

}

class DebitCard implements PaymentStrategy {

    @Override
    public void processPayment() {

        System.out.println("Making payment via Debit Card");
    }

}

public class StrategyPattern {

    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        paymentService.setPaymentStrategy(new CreditCard());
        paymentService.pay();
    }
    
}
