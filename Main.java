class Employee {


    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    public double calculateSalary() {
        return basicSalary;
    }
}

class Developer extends Employee {

    Developer(int employeeId, String employeeName, double basicSalary) {
        super(employeeId, employeeName, basicSalary);
    }

    @Override
    public double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }
}

public class Main {
    public static void main(String[] args) {

        Developer dev = new Developer(101, "Kiran", 50000);

        System.out.println("Final Salary = " + dev.calculateSalary());
    }
}
    

