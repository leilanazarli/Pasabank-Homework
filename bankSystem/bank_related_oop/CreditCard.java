package bankSystem.bank_related_oop;

import java.math.BigDecimal;

public class CreditCard extends BankCard{
   private BigDecimal totalLimit ;
   private  BigDecimal interestDebt ;
   private AccountType cardType ;
   
    public enum AccountType{
        STANDARD,
        PLUS,
        
    }
    
    // constructor
    public CreditCard(String cardNumber , String ownerName , double balance, AccountStatus status,BigDecimal totalLimit ,BigDecimal interestDebt , AccountType cardType){
        super(cardNumber, ownerName, balance, status);
        this.totalLimit=totalLimit;
        this.interestDebt=BigDecimal.ZERO;
        this.cardType=cardType;
        
        if (cardType==AccountType.STANDARD) {
             this.interestDebt=new BigDecimal(10);
             
        }else if(cardType==AccountType.PLUS){
            this.interestDebt=new BigDecimal(8);
        }
    }

    @Override
    public void executePayment(double amount) {
        super.executePayment(amount);
        var balanced=super.getBalance();
        if (balanced>=amount) {
           
        }
    }
    
    
    
}
