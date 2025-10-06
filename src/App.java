import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        String namn = "";
        int perNum = 0;
        String email = "";
        int mobilNum = 0;
        String klass = "";
        String program = "";

        System.out.println("Registrera en elev till vår fina skola:");

        
        System.out.println("Namn:");
        namn = scanner.nextLine();

        System.out.println("Personnummer:");
        perNum = scanner.nextInt();
        scanner.nextLine(); // töm radbrytningen

        System.out.println("Email:");
        email = scanner.nextLine();

        System.out.println("Mobilnummer:");
        mobilNum = scanner.nextInt();
        scanner.nextLine(); 

        System.out.println("Klass:");
        klass = scanner.nextLine();

        System.out.println("Program/linje:");
        program = scanner.nextLine();

        Elever elev = new Elever(namn, perNum, email, mobilNum, klass, program);

        elev.SkrivUt();

    }
}
