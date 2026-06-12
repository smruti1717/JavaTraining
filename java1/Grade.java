package java1;
import java.util.Scanner;
public class Grade {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter marks:");
		int marks=sc.nextInt();
		if(marks>90) {
			System.out.println("Grade is A");
		}
		else if(marks>80 && marks<=90) {
			System.out.println("Grade is B");
		}
		else if(marks>70 && marks<=80) {
			System.out.println("Grade is C");
		}
		else if(marks>60 && marks<=70) {
			System.out.println("Grade is D");
		}
		else {
			System.out.println("Grade is F");
		}
	}
 
}
