package bankSystem.bank_related_oop;

public class BankCard {
    private String cardNumber;
    private String ownerName;
    private double balance;
    private AccountStatus status;
    
    public enum AccountStatus{
        ACTIVE,
        BLOCKED,
        EXPIRED
        
    }
    //constructor
         public BankCard(){
         
         }
        public BankCard(String cardNumber , String ownerName , double balance, AccountStatus status){
            this.cardNumber=cardNumber;
            this.ownerName=ownerName;
            this.balance=balance;
            this.status=status;
            
            
        }
        
        public String getcardNumber(){
            return cardNumber;
        }
        public String getOwnerName(){
            return ownerName;
        }
        public AccountStatus  getStatus(){
           return  status;
        }
        public double getBalance(){
            return balance;
        }
    public void  deposit(double amount){
            if(amount>0) {
                 balance+=amount;
                 System.out.println("Now you have "+ balance + "AZN");
            }
                
    }
    public void withdraw(double amount){
        if (amount>0 && amount<=balance) {
           balance-=amount;
            System.out.println("sufficient funds. " + balance +" AZN"+ " left on the balance " );
            
        }
        else{
        System.out.println("Insufficient funds! " + "You have just "+ balance + "AZN");
        }
    }
    public void executePayment( double amount){
        
        switch (status ) {
            case ACTIVE:
                System.out.println("Card Active");
                break;
            case BLOCKED :
                System.out.println("Card status is not eligible for payment. Status blocked.");
                break;
            case EXPIRED:
                System.out.println("Card has expired. Please renew or contact support.");
                break;
            default:
                throw new AssertionError();
        }
        
        if(balance>=amount){
            balance-=amount;
             System.out.println("Payment successful! Remaining balance: " + balance);
        }else{
            System.out.println("Insufficient funds! " + balance);
        }
        
    }
 
}
