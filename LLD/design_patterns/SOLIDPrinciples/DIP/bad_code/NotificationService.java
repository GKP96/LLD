package LLD.design_patterns.SOLIDPrinciples.DIP.bad_code;

public class NotificationService {
    

    private SendEmail sendEmail;
    private SendSms sendSms;

    public NotificationService(){
        sendEmail = new SendEmail();
        sendSms = new SendSms();
    }

    public void notify(String message){
        sendEmail.send(message);
        sendSms.send(message);
    }

}
// In this example Notification service(high level module) is tightly coupled with SendEmail and SendSms class(low level module)
// This is the violation of Dependency Inversion Principle.

