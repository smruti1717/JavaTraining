package java1;
import java.util.Scanner;
public class Forder {
	
	static int orderfood(String foodname) {

	    if (foodname.equals("Pizza")) {
	        return 200;
	    }
	    else if (foodname.equals("Burger")) { 
	    	
	        return 100;
	    }
	    else if (foodname.equals("Pasta")) {
	        return 150;
	    }
	    else if (foodname.equals("Salad")) {
	        return 50;
	    }
	    else {
	        return 0;
	    }
	}
	
	static int Deliverycharge(int km) {
		if(km<10) {
			return km*2;
		}
		else if(km<20) {
			return km*3;
		}
		else if(km<30) {
			return km*4;
		}
		else {
			return km*5;
		}
	}
	  static int Applycoupon(int amount) {
	        Scanner sc = new Scanner(System.in);

	        System.out.println("Do you have a coupon code? (yes/no)");
	        String answer = sc.nextLine();

	        if (answer.equalsIgnoreCase("yes")) {
	            System.out.println("Enter coupon code:");
	            String code = sc.nextLine();

	            if (code.equalsIgnoreCase("IPLRCB")) {
	                System.out.println("10% discount applied");
	                return amount - (amount * 10 / 100);
	            }
	            else {
	                System.out.println("Invalid coupon code");
	            }
	        }

	        return amount;
	    }

	    static int GST(int total) {
	        return (int)(total * 0.18);
	    }

	    static int Finalamount(int total, int gst) {
	        return total + gst;
	    }

	    public static void main(String[] args) {

	    	Scanner sc = new Scanner(System.in);

	    	System.out.println("Enter the item you want to order (Pizza/Burger/Pasta/Salad):");
	    	String food = sc.next();

	    	int price = orderfood(food);

	    	System.out.println("You entered: " + food);

	      
	        System.out.println("Enter distance in km:");
	        int km = sc.nextInt();
	        sc.nextLine();

	        int deliveryCharge = Deliverycharge(km);

	        int subtotal = price + deliveryCharge;

	        subtotal = Applycoupon(subtotal);

	        int gst = GST(subtotal);

	        int finalAmount = Finalamount(subtotal, gst);

	        System.out.println("\n----- BILL -----");
	        System.out.println("Food Item      : " + food);
	        System.out.println("Food Price     : " + price);
	        System.out.println("Delivery Charge: " + deliveryCharge);
	        System.out.println("GST (18%)      : " + gst);
	        System.out.println("Final Amount   : " + finalAmount);
	    }
	}