package java1FoodDel;

public class App {
	public static void main(String[] args ) {
		   Foodorder cust1 = new Foodorder();
	        Foodorder cust2 = new Foodorder();


	        System.out.println("Customer 1 Order:");

	        cust1.order();
	        cust1.order("");
	        cust1.order("Burger", 2);


	        System.out.println("\nCustomer 2 Order:");

	        cust2.order("Pasta", -3, 10);

	        String items[] = {"Pizza", "Burger"};
	        int qty[] = {2, 3};

	        cust2.order(items, qty);
	    }
	}
