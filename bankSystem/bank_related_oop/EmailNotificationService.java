package bankSystem.bank_related_oop;

public class EmailNotificationService implements NotificationService {

    private String senderEmail;
    
    public EmailNotificationService(String senderEmail){
        this.senderEmail=senderEmail;
    }
    public String getEmail(){
        return senderEmail;
    }
    @Override
    public void sendNotification(String message, String recipient) {
        System.out.println("Email: "+senderEmail+ " Message: "+ message+ " To: " + recipient);
    }
    
}

