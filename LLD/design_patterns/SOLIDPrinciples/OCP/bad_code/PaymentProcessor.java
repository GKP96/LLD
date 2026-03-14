package LLD.design_patterns.SOLIDPrinciples.OCP.bad_code;



public class PaymentProcessor {
    public void processPayment(String paymentMethod,double amount){
        if(paymentMethod.equals("CreditCard")){
            //business logic
            System.out.println("Making payment via Credit Card :" + amount);
        }
        else if(paymentMethod.equals("Debit Card")){
            //business logic
            System.out.println("Making payment via Debit Card :" + amount);
        }
        else if(paymentMethod.equals("Paypal")){
            //business logic
            System.out.println("Making payment via PayPal :" + amount);
        }
        else{
            throw new IllegalArgumentException("Unsupported payment method " +paymentMethod);
        }
    }
}
/*
The problem of this code is we need to modify this class if we need to add one more payment method like UPI.

 */

