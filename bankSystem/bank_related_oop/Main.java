package bankSystem.bank_related_oop;

public class Main {
    public static void main(String[] args) {
        BankCard card1=new BankCard("1234 2345 2346 3456", "Leyla Nezerli", 2000 ,BankCard.AccountStatus.ACTIVE);
        BankCard card2=new BankCard("7634 0956 1237 3456", "Mehemmed Nezerli", 2500, BankCard.AccountStatus.BLOCKED);
        BankCard card3=new BankCard("5436 0956 1237 3456", "Muraz Nezerli", 745, BankCard.AccountStatus.EXPIRED);
        
        // card1.deposit(23); 
        // card2.deposit(456); 
        // card1.withdraw(234);
        // card2.withdraw(3000);
        
        // NotificationService service=new EmailNotificationService("leyla@gmail.com");
        // service.sendNotification("hello" , "Leyla");
        // NotificationService service2=new SMSNotificationService("+994556779521");
        // service2.sendNotification("necesen?", "Nezer");
        
        card1.executePayment(200);
        // card2.executePayment(4000);
        // card3.executePayment(20);
    }
}
