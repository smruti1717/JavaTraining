package java1payrollsystem;
public class Main {

    public static void main(String[] args) {

        Developer dev1 = new Developer(1, "Amit", 50000, 10000);
        Developer dev2 = new Developer(2, "Rahul", 50000, 5000);

        
        HR hr = new HR(3, "Sneha", 40000, 8000);
    
        Marketing marketing = new Marketing(4, "Riya", 45000, 12000);


        System.out.println("Developer 1 Annual Salary: "
                + dev1.calculateAnnualSalary());

        System.out.println("Developer 2 Annual Salary: "
                + dev2.calculateAnnualSalary());

        System.out.println("HR Annual Salary: "
                + hr.calculateAnnualSalary());

        System.out.println("Marketing Annual Salary: "
                + marketing.calculateAnnualSalary());


        if(dev1.equals(dev2)) {
            System.out.println("Developer 1 and Developer 2 have same salary");
        }
        else {
            System.out.println("Developer salaries are different");
        }
    }
}