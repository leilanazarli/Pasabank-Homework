package w02s02_hometask.customdate;

public class CustomDateTest {
    public static void main(String[] args) {
        Customdate date1=new Customdate(12, 3, 2020);
        Customdate date2=new Customdate(4, 4, 2025);
        
        System.out.println("date month: "+ date1.getaMonth());
        System.out.println("date display: "+ date1.displayDate());
        System.out.println("date difference: "+ date1.difference(date2));
        System.out.println("date compare: "+ date1.compare(date2));
         date1.displayFormatted();
        
        
    }
}
