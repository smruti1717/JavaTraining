package java1;

public class Stringemloy {

    static void Findbyfirstname(String Employees[]) {
        String input = "Neha";

        for (String name : Employees) {
            if (name.startsWith(input)) {
                System.out.println("Found: " + name);
            }
        }
    }

    static void Findbylastname(String Employees[]) {
        String input = "Shukla";

        for (String name : Employees) {
            if (name.endsWith(input)) {
                System.out.println("Found: " + name);
            }
        }
    }

    static void countofEmp(String Employees[]) {
        System.out.println("No of Employees = " + Employees.length);
    }

    static void LongestName(String Employees[]) {
        String longest = Employees[0];

        for (String name : Employees) {
            if (name.length() > longest.length()) {
                longest = name;
            }
        }

        System.out.println("Longest Name = " + longest);
    }

    static void UpperCase(String Employees[]) {
        for (String name : Employees) {
            System.out.println(name.toUpperCase());
        }
    }

    public static void main(String[] args) {

        String Employees[] = {
                "Neha Kumar",
                "Vidhi Shukla",
                "Simran Rana",
                "Nidhi Gupta",
                "Varsha Rode"
        };

        Findbyfirstname(Employees);
        Findbylastname(Employees);
        countofEmp(Employees);
        LongestName(Employees);
        UpperCase(Employees);
    }
}