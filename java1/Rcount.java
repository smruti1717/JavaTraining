package java1;
import java.util.Scanner;
public class Rcount {
	
	static int count(int num) {
		if(num==0) {
			return 0;
		}
		else {
			return (1+count(num/10));
		}
	}
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter a number:");
			int num=sc.nextInt();
			int result=count(num);
			System.out.println("Number of digits = "+result);
		
	}

}
