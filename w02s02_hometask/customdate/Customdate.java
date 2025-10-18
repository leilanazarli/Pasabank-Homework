package w02s02_hometask.customdate;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Customdate {
    private int aMonth;
    private int aDay;
    private int aYear;
    
    
    public Customdate(int aMonth ,int aDay , int aYear){
    this.aMonth=aMonth;
    this.aDay=aDay;
    
        if(aYear%4==0 && aYear%100!=0 ||aYear%400==0){
            this.aYear=aYear;
        }
    }
    public int getaMonth(){
        return this.aMonth;
    }
    public int getaDay(){
        return this.aDay;
    }
    public int getaYear(){
        return this.aYear;
    }
    public void setAmonth(int aMonth){
        this.aMonth=aMonth;
    }
    public void setAday(int aDay){
        this.aDay=aDay;
    }
    public void setAyear(int Ayear){
        this.aYear=aYear;
    }
    
    public String displayDate() {
        return (aYear+"/"+ aMonth+"/"+ aDay);
    
    }
    public int difference(Customdate date){
        LocalDate d1=LocalDate.of(this.aYear, this.aMonth, this.aDay);
        LocalDate d2=LocalDate.of(date.aYear,date.aMonth , date.aDay);
        
        return  (int) Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }
    public int compare(Customdate date){
        int com=difference(date);
          if (com>0) 
            return com=1;
          else if (com<0)
            return com=-1;
        
        return com=0;
    }
    public void  displayFormatted(){
         LocalDate d = LocalDate.of(aYear, aMonth, aDay);
        String mon = d.getMonth().getDisplayName(TextStyle.FULL,Locale.ENGLISH);
         System.out.println(aDay + " "+mon+" " + aYear);
        
    } 
    
}
