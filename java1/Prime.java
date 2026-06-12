package java1;
import java.util.Scanner;
public class Prime {
	public static void main(String [] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		for(int i=2;i<num;i++) {
			if(num%i==0) {
				System.out.println("Not a prime number");
				return;
			
			} else {
				System.out.println("Prime number");
			}
		}
	}

}
