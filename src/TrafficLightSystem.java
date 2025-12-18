import java.util.Scanner;

public class TrafficLightSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter traffic light color (RED/YELLOW/GREEN): ");
        String color = sc.next().toUpperCase();

        if (color.equals("RED")) {
            System.out.println("STOP");
        } else if (color.equals("YELLOW")) {
            System.out.println("READY / SLOW DOWN");
        } else if (color.equals("GREEN")) {
            System.out.println("GO");
        } else {
            System.out.println("Invalid color");
        }

        sc.close();
    }
}
