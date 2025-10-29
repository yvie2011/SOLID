package ISP.Avant_ISP;

public class Main {
    public static void main(String[] args) {
        Worker human = new HumanWorker();
        Worker robot = new RobotWorker();
        human.work();
        human.eat();

        robot.work();
        robot.eat(); // Erreur : les robots ne mangent pas
}

}
