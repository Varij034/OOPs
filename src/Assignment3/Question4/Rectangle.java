package Assignment3.Question4;
public class Rectangle extends Shape {
    double length , breadth;

    public Rectangle(String color, double length, double breadth) {
        super(color);
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double calculateArea() {
        System.out.println("The area of rectangle is : "+length * breadth);
        return length * breadth;
    }

    @Override
    void draw() {
        System.out.println("Drawing circle of color :" + color);
    }
}
