package java1FoodDel;

public class Foodorder {

    void order() {
        System.out.println("No item selected");
    }


    void order(String name) {

        if(name == null || name.isEmpty()) {
            System.out.println("Item name cannot be empty");
            return;
        }

        System.out.println("Ordered item: " + name);
    }


    void order(String name, int qty) {

        if(name == null || name.isEmpty()) {
            System.out.println("Item name cannot be empty");
            return;
        }

        if(qty <= 0) {
            System.out.println("Quantity cannot be negative or zero");
            return;
        }

        int price = 30;
        int total = qty * price;

        System.out.println("Item: " + name +
                " Quantity: " + qty +
                " Total: " + total);
    }


    void order(String item, int quantity, double discount) {

        if(quantity <= 0) {
            System.out.println("Quantity cannot be negative or zero");
            return;
        }

        if(discount < 0 || discount > 100) {
            System.out.println("Discount should be between 0 and 100%");
            return;
        }

        int price = 30;

        double total = quantity * price;

        total = total - (total * discount / 100);

        System.out.println("Item: " + item);
        System.out.println("Total after discount: " + total);
    }


    void order(String item[], int quantity[]) {


        if(item.length != quantity.length) {
            System.out.println("Items and quantity count must be same");
            return;
        }


        int grandTotal = 0;
        int price = 200;


        for(int i = 0; i < item.length; i++) {


            if(quantity[i] <= 0) {
                System.out.println("Quantity of " + item[i] + 
                                   " cannot be negative or zero");
                return;
            }


            int total = quantity[i] * price;

            grandTotal += total;


            System.out.println("Item: " + item[i] +
                    " Quantity: " + quantity[i] +
                    " Total: " + total);
        }


        System.out.println("Grand Total: " + grandTotal);
    }
}