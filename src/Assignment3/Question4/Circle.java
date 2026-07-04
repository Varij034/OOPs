package Assignment3.Question4;
import java.util.*;
public class Circle extends Shape{
    double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    double calculateArea() {
        System.out.println("The area of circle is : "+Math.PI * radius * radius);
        return Math.PI * radius * radius;
    }

    @Override
    void draw() {
        System.out.println("Drawing Circle of color :" + color);
    }
}
