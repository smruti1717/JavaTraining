package java1;
import java.util.Scanner;

public class Fcab {

    static double calculate(String typeoftaxi, int travelDist) {

        if (typeoftaxi.equals("bike")) {
            return travelDist * 20;
        }

        else if (typeoftaxi.equals("car")) {
            return travelDist * 25;
        }

        else if(typeoftaxi.equals("rental")) {

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter hours:");
            int hour = sc.nextInt();

            if(hour > 2)
                return hour * 40;
            else if(hour > 1)
                return hour * 30;
            else
                return hour * 25;
        }

        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the type of taxi (bike, car, rental):");
        String typeoftaxi = sc.nextLine();

        double fare;

        if (typeoftaxi.equals("bike") || typeoftaxi.equals("car")) {

            System.out.println("Enter distance in km:");
            int km = sc.nextInt();

            fare = calculate(typeoftaxi, km);
        }

        else if (typeoftaxi.equals("rental")) {

            fare = calculate(typeoftaxi, 0);
        }

        else {
            System.out.println("Invalid taxi type");
            return;
        }

        System.out.println("Fare = " + fare);

        sc.close();
    }
}