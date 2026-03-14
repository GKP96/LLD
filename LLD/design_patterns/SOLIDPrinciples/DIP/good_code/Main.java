package LLD.design_patterns.SOLIDPrinciples.DIP.good_code;

public class Main {
    

    public static void main(String[] args) {
        SendEmail sendEmail = new SendEmail();
        SendSMS sendSMS = new SendSMS();
        NotificationService notificationService = new NotificationService(sendEmail);

        notificationService.sendNotification("Your product has been shipped");

        NotificationService notificationService2 = new NotificationService(sendSMS);

        notificationService2.sendNotification("OTP is 1234");

    }
}
