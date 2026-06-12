package java1;
import java.util.Scanner;
public class Area {
		public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter radius of circle:");
		double radius=sc.nextInt();
		double area=3.14*radius*radius;
		System.out.println("Area of circle is:"+area);
			
	}
}
