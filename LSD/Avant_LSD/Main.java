package LSD.Avant_LSD;

public class Main {
    public static void main(String[] args) {
        Rectangle rectangle1 = new Square();
        rectangle1.setWidth(5);
        rectangle1.setHeight(4);
        System.out.println("Aire du Carré = " + rectangle1.getArea());
    }
}
