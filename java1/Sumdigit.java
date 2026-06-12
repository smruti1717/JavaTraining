package java1;
import java.util.Scanner;
public class Sumdigit {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int num=sc.nextInt();
		int sum=0;
		while(num>0) {
			int rem=num%10;
			sum=sum+rem;
			num=num/10;
			
		}
		System.out.println("sum of digits is " +sum);
		
		
	}

}
