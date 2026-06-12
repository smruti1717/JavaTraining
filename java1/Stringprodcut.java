package java1;

// display -> Laptop = 50000
// most expensive product
// cheapest product
// search product by name
// calculate total inventory value

public class Stringprodcut {

    static void display(String Products[], double prices[]) {
        for (int i = 0; i < Products.length; i++) {
            System.out.println(Products[i] + " = " + prices[i]);
        }
    }

    static void expensive(String Products[], double prices[]) {
        int maxIndex = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] > prices[maxIndex]) {
                maxIndex = i;
            }
        }

        System.out.println("Most Expensive Product: "
                + Products[maxIndex] + " = " + prices[maxIndex]);
    }

    static void cheapest(String Products[], double prices[]) {
        int minIndex = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < prices[minIndex]) {
                minIndex = i;
            }
        }

        System.out.println("Cheapest Product: "
                + Products[minIndex] + " = " + prices[minIndex]);
    }

    static void searchbyname(String Products[], double prices[]) {
        String search = "Mouse";
        boolean found = false;

        for (int i = 0; i < Products.length; i++) {
            if (Products[i].equalsIgnoreCase(search)) {
                System.out.println("Found: "
                        + Products[i] + " = " + prices[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Product Not Found");
        }
    }

    static void calculatetotal(double prices[]) {
        double total = 0;

        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }

        System.out.println("Total Inventory Value = " + total);
    }

    public static void main(String[] args) {

        String Products[] = {
                "Laptop",
                "Mouse",
                "Keyboard",
                "Monitor",
                "Phone"
        };

        double prices[] = {
                50000,
                500,
                1500,
                12000,
                30000
        };

        display(Products, prices);
        expensive(Products, prices);
        cheapest(Products, prices);
        searchbyname(Products, prices);
        calculatetotal(prices);
    }
}