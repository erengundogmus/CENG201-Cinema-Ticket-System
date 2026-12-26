import java.util.Scanner;
import system.CinemaSystem;

/*interactive console menu */
public class CinemaApp {

    private static CinemaSystem cinema =new CinemaSystem();
    private static Scanner scanner =new Scanner(System.in);

    public static void main(String[] args) {
        boolean running =true;
        while (running) {
            printMenu();
            int choice =readInt("Choose an option: ");
            
            switch (choice) {
                case 0:
                    running =false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option, please try again.");
            }
            System.out.println();
        }
        scanner.close();
    }

    /*menu options*/
    private static void printMenu() {
        System.out.println("========== CINEMA MENU ==========");
        System.out.println("1. Add a ticket");
        System.out.println("2. Cancel a ticket");
        System.out.println("3. Add a customer to the waiting queue");
        System.out.println("4. Process the next waiting customer");
        System.out.println("5. Show the system state");
        System.out.println("6. Sort tickets by show time");
        System.out.println("0. Exit");
    }



    /*readin a number and asks again until user types a valid number*/
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            if (!scanner.hasNextLine()) {
                return 0;
            }

            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
