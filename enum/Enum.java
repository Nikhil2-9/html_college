// import java.util.io;
import java.util.Scanner;
enum TrafficLight{
    RED,
    YELLOW,
    GREEN;
}
class main{
    public static void main(String[]args) throws InterruptedException{
        TrafficLight light=TrafficLight.RED;
        while(true){
            switch(light){
                case RED:
                System.out.println("RED");
                Thread.sleep(6000);
                light=TrafficLight.YELLOW;
                break;
                case YELLOW:
                System.out.println("YELLOW");
                Thread.sleep(6000);
                light=TrafficLight.GREEN;
                break;
                case GREEN:
                System.out.println("GREEN");
                Thread.sleep(6000);
                light=TrafficLight.RED;
                break;
            }

            }
        }
    }
