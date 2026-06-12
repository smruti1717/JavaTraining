package java1payrollsystem;

abstract class Employee {

    int employeeId;
    String name;
    double salary;

    Employee(int employeeId, String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }
    @Override
    public boolean equals(Object obj) {

        Employee e = (Employee)obj;

        return this.salary == e.salary;
    }

    abstract double calculateAnnualSalary();
}