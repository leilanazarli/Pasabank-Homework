package w02s02_hometask.secondTask;

public class InvoiceTest {
    public static void main(String[] args) {
        Invoice item1 = new Invoice("B3", "computer", 35, 450.5);
        Invoice item2=new Invoice("A2","notebook" , 245, 900.89);
         System.out.println("item1: " + item1.getPartnumber());
        System.out.println("get invoice Amount: "+ item1.getInvoiceAmount()); 
        System.out.println("get invoice Amount: "+ item2.getInvoiceAmount()); 
    }
}
