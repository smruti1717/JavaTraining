package java1;
import java.util.Scanner;
public class Forloop {
	public static void main(String [] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENter no:");
		int input=sc.nextInt();
		int i;
		for(i=1;i<=10;i++) {
			System.out.println(input+"*"+i+"="+input*i);
			
			
		}
	}

}
