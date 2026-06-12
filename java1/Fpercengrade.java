package java1;
import java.util.Scanner;
public class Fpercengrade {
	
	static double percentage (int s1,int s2,int s3,int s4,int s5) {
		int sum=s1+s2+s3+s4+s5;
		return sum/5.0;
	}
	
	  static void grade(double per) {
	        if (per >= 90)
	            System.out.println("Grade A");
	        else if (per >= 75)
	            System.out.println("Grade B");
	        else if (per >= 60)
	            System.out.println("Grade C");
	        else if (per >= 40)
	            System.out.println("Grade D");
	        else
	            System.out.println("Fail");
	    }
		
		public static void main(String[] args) {
			
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter marks of 5 subjects:");
			int s1=sc.nextInt();
			int s2=sc.nextInt();
			int s3=sc.nextInt();
			int s4=sc.nextInt();
			int s5=sc.nextInt();
			
			double per=percentage(s1,s2,s3,s4,s5);
			System.out.println("Percentage: "+per);
			
			grade(per);
		
	}

}
