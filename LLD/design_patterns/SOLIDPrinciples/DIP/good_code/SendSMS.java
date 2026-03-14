package LLD.design_patterns.SOLIDPrinciples.DIP.good_code;

public class SendSMS implements NotificationChannel {

    @Override
    public void send(String message) {
       
        System.out.println("Sending SMS ... "+message);
    }
    
}
