abstract class Shape {

    // Abstract method
    abstract void calculateArea();

    // Concrete method
    void displayShape() {
        System.out.println("Displaying shape");
    }
}class Circle extends Shape {
    double radius = 5;

    @Override
    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + area);
    }
}class Rectangle extends Shape {
    double length = 4;
    double breadth = 6;

    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Area of Rectangle: " + area);
    }
}public class MainQ5{
    public static void main(String[] args) {
        // Shape reference (cannot create Shape object)
        Shape shape;

        // Circle object
        shape = new Circle();
        shape.displayShape();
        shape.calculateArea();

        System.out.println("----------------");

        // Rectangle object
        shape = new Rectangle();
        shape.displayShape();
        shape.calculateArea();
    }
}



