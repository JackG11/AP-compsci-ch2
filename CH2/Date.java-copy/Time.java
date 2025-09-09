public class Time {
    public static void main(String[] args){
    double hour = 13;
    double minute = hour * 60;
    double seconds = minute * 60;
    double secremains;
    double startTime = seconds;
    
    System.out.println( "seconds since midnight:" +seconds+" ");
    secremains = 86400-seconds;
    System.out.println( "seconds remaining:" +secremains+ " ");
    System.out.println( "percentage of day passed:" + ((seconds/86400)*100) + "% ");
    
    hour = 13.5;
    System.out.print( "elapsed time since beginning:" + ((hour * 3600)- startTime)+ "s ");
    }
}
