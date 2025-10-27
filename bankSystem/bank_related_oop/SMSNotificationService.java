package bankSystem.bank_related_oop;

public class SMSNotificationService implements NotificationService {
    private String   senderNumber ;
    
        public SMSNotificationService(String senderNumber){
            this.senderNumber=senderNumber;
            }
        public String  getNumber(){
            return  senderNumber;
        }    
    @Override
    public void sendNotification(String message, String recipient) {
        
        System.out.println("Number: "+senderNumber + " Message: "+ message+ " To: " + recipient);
        
    }
    
    
}
