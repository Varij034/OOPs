package Assignment3.Question4;
abstract class Shape {
    String color;

    public Shape(String color) {
        this.color = color;
    }
    abstract double calculateArea();
    abstract void draw();
}
