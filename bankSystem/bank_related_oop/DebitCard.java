package bankSystem.bank_related_oop;

import java.math.BigDecimal;

public class DebitCard extends BankCard {
    private double cashbackRate ;
    private double currentCashback ;
    
    public DebitCard (String cardNumber , String ownerName , double balance, AccountStatus status,double  cashbackRate , double currentCashback ){
        super(cardNumber, ownerName, balance, status);
        this.cashbackRate=cashbackRate;
        this.currentCashback=0.0;
    }

    @Override
    public void executePayment(double amount) {
        // TODO Auto-generated method stub
        super.executePayment(amount);
        var balanced=super.getBalance();
        if(balanced>=amount){
           balanced -=amount;
            double cashback=amount *  cashbackRate/100;
           currentCashback+= cashback;
           System.out.println("Purchase successful. Cashback earned: " + cashback);
        }else{
              System.out.println("Insufficient funds");
        }
    }
    
}
