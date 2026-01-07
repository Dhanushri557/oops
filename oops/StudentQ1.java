class StudentQ1 {
    // Attributes
    String name;
    int rollNumber;
    int marks;

    // Method to set details
    void setDetails(String name, int rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to display details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Passed: " + isPassed());
        System.out.println("--------------------");
    }

    // Method to check pass/fail
    boolean isPassed() {
        return marks >= 40;
    }
}
public class Main {
    public static void main(String[] args) {
        // Create Student objects
        Student s1 = new Student();
        Student s2 = new Student();

        // Set details
        s1.setDetails("Amit", 101, 75);
        s2.setDetails("Neha", 102, 35);

        // Display details
        s1.displayDetails();
        s2.displayDetails();
    }
}
