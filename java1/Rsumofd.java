package java1;
import java.util.Scanner;
public class Rsumofd {
	
	static int sumofdigit (int num) {
		
		if(num==0) {
			return 0;
		}
		else {
			return (num%10+sumofdigit(num/10));
		}
	}
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter a number:");
			int num=sc.nextInt();
			int result=sumofdigit(num);
			System.out.println("Sum of digits = "+result);
		}
		
	}


