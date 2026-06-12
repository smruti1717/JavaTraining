package java1;
import java.util.Scanner;
public class Greatdigit {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the no:");
		int num=sc.nextInt();
		int great=0;
		while(num>0) {
			int digit=num%10;
			if(digit>great) {
				great=digit;
			}
			num=num/10;
		}
		System.out.println("Greatest digit is " +great);
		
	}

}
