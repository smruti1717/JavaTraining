package java1;
import java.util.Scanner;
public class Electricity {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter no of units:");
		int units=sc.nextInt();
		if(units<100) {
			double bill=units*1;
			System.out.println("Electricity bill is:"+bill);
		}
		else if(units<=200 && units>100) {
			 double bill=100*1+(units-100)*2;
			 System.out.println("Electricity bill is:"+bill);
		}
		else if(units<=300 && units>200) {
			double bill=100*1+100*2+(units-200)*3;
			System.out.println("Electricity bill is:"+bill);
		}
		else  {
			double bill=units-300*4 ;
					System.out.println("Electricity bill is:"+bill);
			}
	}

}
