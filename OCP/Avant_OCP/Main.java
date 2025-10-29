package OCP.Avant_OCP;

public class Main {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();

        Rectangle rect = new Rectangle(5, 3);
        Circle circle = new Circle(4);

        System.out.println("Aire du rectangle : " + calculator.calculateArea(rect));
        System.out.println("Aire du cercle : " + calculator.calculateArea(circle));
    }
}
