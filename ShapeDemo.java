// Parent class: Shape
abstract class Shape {

    // protected variable -> accessible in child classes
    protected String name;

    // public constructor -> accessible from anywhere
    public Shape(String name) {
        this.name = name;
    }

    // public abstract method -> must be implemented by child classes
    public abstract double area();

    // public method
    public void display() {
        System.out.println("Shape: " + name);
        System.out.println("Area: " + area());
        System.out.println("----------------------");
    }
}

// Child class: Rectangle
class Rectangle extends Shape {

    // private fields -> only accessible inside this class
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    // overriding area()
    public double area() {
        return length * width;
    }
}

// Child class: Circle
class Circle extends Shape {

    // private field
    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    // overriding area()
    public double area() {
        return Math.PI * radius * radius;
    }
}

// Main class to run the program
public class ShapeDemo {

    public static void main(String[] args) {

        Shape rect = new Rectangle(10, 5);
        rect.display();

        Shape circle = new Circle(7);
        circle.display();
    }
}

