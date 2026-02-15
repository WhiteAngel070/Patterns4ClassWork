import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите тип документа: report, resume, letter, invoice");
        String type = scanner.nextLine();

        DocumentCreator creator = null;

        switch (type.toLowerCase()) {
            case "report":
                creator = new ReportCreator();
                break;
            case "resume":
                creator = new ResumeCreator();
                break;
            case "letter":
                creator = new LetterCreator();
                break;
            case "invoice":
                creator = new InvoiceCreator();
                break;
            default:
                System.out.println("Error");
                return;
        }

        creator.openDocument();
    }
}
