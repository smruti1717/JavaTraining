package java1payrollsystem;

class Marketing extends Employee {

    double incentive;

    Marketing(int id, String name, double salary, double incentive) {
        super(id, name, salary);
        this.incentive = incentive;
    }

    @Override
    double calculateAnnualSalary() {
        return salary + incentive;
    }
}
