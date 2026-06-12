package java1;
import java.util.Scanner;
public class Discount {
	
	static double discount(double price) {
		if(price>1000) {
			return price*0.1;
		}
		else if(price>2000) {
			return price*0.2;
		}
		else if(price>5000) {
			return price*0.25;
	}
		else {
			return 0;
	}
	}
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the price:");
		double price=sc.nextDouble();
		
		double dis=discount(price);
		System.out.println("Discount: "+dis);
		
		double finalPrice=price-dis;
		System.out.println("Final Price: "+finalPrice);
		
	}

}
	
	
	


