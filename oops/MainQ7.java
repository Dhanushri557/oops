class Student {

    // Attributes with different access modifiers
    public String name;          // public
    private int marks;           // private
    protected String grade;      // protected
    int rollNumber;              // default

    // Public method to set marks
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
            calculateGrade();
        } else {
            System.out.println("Invalid marks");
        }
    }

    // Private method to calculate grade
    private void calculateGrade() {
        if (marks >= 75)
            grade = "A";
        else if (marks >= 50)
            grade = "B";
        else
            grade = "C";
    }

    // Public method to get grade
    public String getGrade() {
        return grade;
    }

    // Protected method
    protected void displayBasicInfo() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
    }
}
class Teacher extends Student {

    void showStudentInfo() {
        displayBasicInfo();          // protected method
        System.out.println("Grade: " + grade); // protected variable
    }
}
public class MainQ7{
    public static void main(String[] args) {

        Teacher student = new Teacher();

        // Accessing public and default members
        student.name = "Rahul";
        student.rollNumber = 101;

        // Setting marks using public method
        student.setMarks(82);

        // Display details
        student.showStudentInfo();

        // Access grade using public method
        System.out.println("Final Grade: " + student.getGrade());
    }
}
