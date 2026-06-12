package java1payrollsystem;

class Developer extends Employee {

    double bonus;

    Developer(int id, String name, double salary, double bonus) {
        super(id, name, salary);
        this.bonus = bonus;
    }

    @Override
    double calculateAnnualSalary() {
        return salary + bonus;
    }
}