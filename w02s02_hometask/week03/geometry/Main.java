
public class Main {
    public static void main(String[] args) {
        Point p1=new Point(3,7);
        Point p2= new Point(6,9);
        Segment s =new Segment(p1, p2);
        Point p=new Point(4,5);
        
        System.out.println("length:" + s.length());
        System.out.println("get Slope:" + s.getslope());
        System.out.println("get Intercept:" + s.getIntercept());
        System.out.println("is on line:" + s.isOnLine(p));
        System.out.println("is on Segment:" + s.isOnSegment(p));

        
    }
}
