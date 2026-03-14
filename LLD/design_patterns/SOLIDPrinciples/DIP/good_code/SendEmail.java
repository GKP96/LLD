package LLD.design_patterns.SOLIDPrinciples.DIP.good_code;

class SendEmail implements NotificationChannel{

    @Override
    public void send(String message) {
       System.out.println("Sending email ... "+message);
    }

    
}