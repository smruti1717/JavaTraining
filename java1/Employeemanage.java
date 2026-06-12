package java1;

public class Employeemanage {

    private boolean insurance;
    private int workingdays;
    private double appraisal;
    private String role;

    public Employeemanage(boolean insurance, int workingdays,
                          double appraisal, String role) {

        this.insurance = insurance;
        this.workingdays = workingdays;
        this.appraisal = appraisal;
        this.role = role;
    }

    public boolean getInsurance() {
        return insurance;
    }

    public void setInsurance(boolean insurance) {
        this.insurance = insurance;
    }

    public int getWorkingdays() {
        return workingdays;
    }

    public void setWorkingdays(int workingdays) {
        this.workingdays = workingdays;
    }

    public double getAppraisal() {
        return appraisal;
    }

    public void setAppraisal(double appraisal) {
        this.appraisal = appraisal;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void showDetails() {
        System.out.println("Insurance: " + insurance);
        System.out.println("Working Days: " + workingdays);
        System.out.println("Appraisal: " + appraisal);
        System.out.println("Role: " + role);
    }

public class Main {
    public static void main(String[] args) {

        Employeemanage e1 =
            new Employeemanage(true, 22, 10.5, "Manager");

        e1.showDetails();
    }
}
}