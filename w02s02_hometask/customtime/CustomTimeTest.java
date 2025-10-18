package w02s02_hometask.customtime;

public class CustomTimeTest {
   public static void main(String[] args) {
       CustomTime time1=new CustomTime(12, 34, 24);
       CustomTime time2=new CustomTime(01, 45, 56);
       
       System.out.println(time1.getaHour());
       System.out.println(time1.getaMinute());
       System.out.println(time1.getaSecond());
       System.out.println(time1.toUniversalString());
       System.out.println(time2.toUniversalString());
       System.out.println(time1.toStandardString());
       System.out.println(time2.toStandardString());
   }
}
