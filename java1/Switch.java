package java1;
import java.util.Scanner;
public class Switch {
	public static void main(String [] args) {
		System.out.println("1.paratha 2.chai 3.coffee 4.juice");
		Scanner sc= new Scanner(System.in);
		int choice=sc.nextInt();
		switch(choice) {
		case 1:
			System.out.println("paratha is selected");
			break;
		case 2:
			System.out.println("chai is selected");
			break;
		case 3:
			System.out.println("coffee is selected");	
			break;
		case 4:
			System.out.println("juice is selected");
			break;
			default:
				System.out.println("invalid choice");
				break;
		}
				
	}

}
