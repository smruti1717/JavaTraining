package java1;
import java.util.Scanner;
public class Student {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
				System.out.println("enter name:");
		String name=sc.next();
		System.out.println("enter marks of 1 subject:");
		int marks1=sc.nextInt();
		System.out.println("enter marks of 2 subject:");
		int marks2=sc.nextInt();
		System.out.println("enter marks of 3 subject:");
		int marks3=sc.nextInt();
		
		double percentage=(marks1+marks2+marks3)/300.0*100;
		System.out.println("percentage is:"+percentage);
	}

}
