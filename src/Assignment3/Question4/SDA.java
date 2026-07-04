package Assignment3.Question4;
public class SDA {
    public static void main(String[] args) {
        Circle gola = new Circle("Red",4);
        Rectangle box = new Rectangle("Blue",5,4);
        gola.calculateArea();
        gola.draw();
        box.draw();
        box.calculateArea();
    }
}
