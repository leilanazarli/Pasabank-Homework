package w02s02_hometask.customtime;

public class CustomTime {
    private int aHour;
    private int aMinute;
    private int aSecond;
    
    //constructor
    public  CustomTime(int aHour , int aMinute , int aSecond){
        this.aHour=aHour;
        this.aMinute=aMinute;
        this.aSecond=aSecond;
    }
    public CustomTime(){
    
    }
    public CustomTime(int aHour){
        this.aHour=aHour;
        this.aMinute=0;
        this.aSecond=0;
        
    }
    public CustomTime(int aHour, int aMinute){
        this.aHour=aHour;
        this.aMinute=aMinute;
        this.aSecond=0;
    }
    //copy constructor
    public CustomTime(CustomTime time){
        this.aHour=time.aHour;
        this.aMinute=time.aMinute;
        this.aSecond=time.aSecond;
        
    }
    //getter
    public int getaHour(){
       return  this.aHour;
    }
    public int getaMinute(){
       return  this.aMinute;
    }
    public int getaSecond(){
       return  this.aSecond;
    }
    public String toUniversalString(){
        return (aHour+ ":"+ aMinute +":" + aSecond);
    }
    public String toStandardString(){
        int newhour;
        String period;
        if(aHour==0 ){
             period="AM";
             newhour=12;
            }
        else if(aHour==12){
            period="PM";
            newhour=12;
        } else if(aHour<12){
            period="AM";
            newhour=aHour;
        }else{
            newhour=aHour-12;
            period="PM";
        }
     
     return (newhour+ ":"+aMinute+":"+aSecond+" " +period);
    }
}
