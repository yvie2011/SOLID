package OCP.Avant_OCP;

class Rectangle {
    private double Height;
    private double Width;
    public Rectangle(double Height, double Width){
        this.Height = Height;
        this.Width = Width;    }
    public double getHeight(){
        return this.Height;
    }
    public double getWidth(){
        return this.Width;
    }

}







public class AreaCalculator {
    public double calculateArea(Object shape) {

    if (shape instanceof Rectangle) {

    Rectangle rectangle = (Rectangle) shape;
    return rectangle.getWidth() * rectangle.getHeight();
    } else if (shape instanceof Circle) {
    Circle circle = (Circle) shape;
    return Math.PI * circle.getRadius() * circle.getRadius();
    }
    throw new IllegalArgumentException("Unknown shape");
    }

}
