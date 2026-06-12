package java1;
import java.util.Scanner;
public class Temp {
	public static void main (String [] args) {
		Scanner sc = new Scanner(System.in);
		   System.out.print("Enter C or F: ");
	        char ch = sc.next().charAt(0);
	        
	        if (ch == 'C' || ch == 'c') {
	            System.out.print("Enter temperature in Celsius: ");
	            double celsius = sc.nextDouble();
	            double fahrenheit = (celsius * 9 / 5) + 32;
	            System.out.println("Temperature in Fahrenheit: " + fahrenheit);
	        }
	        else if (ch == 'F' || ch == 'f') {
	            System.out.print("Enter temperature in Fahrenheit: ");
	            double fahrenheit = sc.nextDouble();
	            double celsius = (fahrenheit - 32) * 5 / 9;
	            System.out.println("Temperature in Celsius: " + celsius);
	        } 
	        else {
	            System.out.println("Invalid input. Please enter C or F.");
	        }
	    }
	}
