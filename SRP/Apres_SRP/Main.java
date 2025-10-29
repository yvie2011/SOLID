
public class Main {
    public static void main(String[] args) {
        // Création du livre
        BookSRP book = new BookSRP(
            "Les principes SOLID",
            "Etudiants de M1-GL",
            "Révision des principes SOLID"
        );

        //  Création des objets responsables de chaque tâche
        BookPrinter printer = new BookPrinter();
        BookSaver saver = new BookSaver();
        BookBusinessLogic business = new BookBusinessLogic();

        // Appels aux méthodes (chaque classe fait son travail)
        printer.printToScreen(book);
        printer.printToHTML(book);

        saver.saveToDatabase(book);
        saver.saveToFile(book, "livre_solid.txt");

        business.emprunter(book, "Marcial");
        business.autreService(book);
    }
}
