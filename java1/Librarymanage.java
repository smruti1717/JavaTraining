package java1;

class Book {

    private static int nextId = 1;
    private static int totalBooks = 0;

    private int bookId;
    private String name;
    private String authorName;
    private String category;
    private double price;
    private int availableCopies;

    Book(String name, String authorName,
         String category, double price,
         int availableCopies) {

        this.bookId = nextId++;
        totalBooks++;

        if (name == null || name.trim().isEmpty()) {
            this.name = "Unknown Book";
        } else {
            this.name = name;
        }

        this.authorName = authorName.trim();
        
        this.category = category;

        if(price < 0)
            this.price = 0;
        else
            this.price = price;
        
        if (availableCopies < 0) {
            this.availableCopies = 0;
        } else {
            this.availableCopies = availableCopies;
        }
    }

    public void display() {
        System.out.println("\nBook ID: " + bookId);
        System.out.println("Name: " + name);
        System.out.println("Author: " + authorName);
        System.out.println("Category: " + category);
        System.out.println("Price: " + price);
        System.out.println("Available Copies: " + availableCopies);
    }

    public void borrowBook() {
        if (availableCopies > 0) {
            availableCopies--;
            System.out.println(name + " borrowed successfully.");
        } else {
            System.out.println(name + " is not available.");
        }
    }

    public void returnBook() {
        availableCopies++;
        System.out.println(name + " returned successfully.");
    }

    public boolean isAvailable() {
        return availableCopies > 0;
    }

    public void updateBookPrice(String role, double newPrice) {
        if (role.equalsIgnoreCase("Librarian")) {
            if (newPrice >= 0) {
                price = newPrice;
                System.out.println("Price Updated.");
            }
        } else {
            System.out.println("Only Librarian can update price.");
        }
    }

    public String getName() {
        return name;
    }

    public String getAuthorName() {
        return authorName;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}

public class Librarymanage {

    public static void main(String[] args) {

        Book[] books = {

            new Book("Java Basics",
                    " James Gosling ",
                    "Programming",
                    500,
                    10),

            new Book("Python Guide",
                    " Guido Van Rossum ",
                    "Programming",
                    350,
                    8),

            new Book("Java Advanced",
                    " James Gosling ",
                    "Programming",
                    900,
                    5),

            new Book("",
                    " Robert Martin ",
                    "Software",
                    700,
                    6)
        };

        for (Book b : books) {
            b.display();
        }

        System.out.println("\nTotal Books Created = "
                + Book.getTotalBooks());

        books[0].borrowBook();
        books[0].returnBook();

        System.out.println("\nAvailable? "
                + books[0].isAvailable());

        books[0].updateBookPrice("Librarian", 650);

        Book expensive = books[0];

        for (Book b : books) {
            if (b.getPrice() > expensive.getPrice()) {
                expensive = b;
            }
        }

        System.out.println("\nMost Expensive Book:");
        expensive.display();

        Book cheapest = books[0];

        for (Book b : books) {
            if (b.getPrice() < cheapest.getPrice()) {
                cheapest = b;
            }
        }

        System.out.println("\nCheapest Book:");
        cheapest.display();

        int javaCount = 0;

        for (Book b : books) {
            if (b.getName().startsWith("Java")) {
                javaCount++;
            }
        }

        System.out.println("\nBooks Starting With Java = "
                + javaCount);

        int authorCount = 0;

        for (Book b : books) {
            if (b.getAuthorName()
                    .equalsIgnoreCase("James Gosling")) {
                authorCount++;
            }
        }

        System.out.println("Books By James Gosling = "
                + authorCount);
        
        int inventory = 0;

        for (Book b : books) {
            inventory += b.getAvailableCopies();
        }

        System.out.println("Total Inventory Copies = "
                + inventory);
    }
}