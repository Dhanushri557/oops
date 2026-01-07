class Employee {

    // Static variables (shared data)
    static String companyName = "ABC Company";
    static int employeeCount = 0;

    // Instance variables
    int employeeId;
    String employeeName;

    // Constructor
    Employee(String name) {
        employeeName = name;
        employeeCount++;                 // increment count
        employeeId = employeeCount;      // auto-generate ID
    }

    // Static method
    static int getEmployeeCount() {
        return employeeCount;
    }

    // Instance method
    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Company Name: " + companyName);
        System.out.println("-------------------");
    }
}
public class MainQ8{
    public static void main(String[] args) {

        // Create Employee objects
        Employee e1 = new Employee("Ravi");
        Employee e2 = new Employee("Anita");
        Employee e3 = new Employee("Kiran");

        // Display employee details
        e1.displayEmployee();
        e2.displayEmployee();
        e3.displayEmployee();

        // Access static method
        System.out.println("Total Employees: " + Employee.getEmployeeCount());
    }
}
