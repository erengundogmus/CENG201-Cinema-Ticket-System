import java.util.Scanner;
import model.CancellationRecord;
import model.SeatRequest;
import model.Ticket;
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
                case 1:
                    addTicket();
                    break;
                case 2:
                    cancelTicket();
                    break;
                case 3:
                    addWaitingCustomer();
                    break;
                case 4:
                    cinema.processWaitingCustomer();
                    break;
                case 5:
                    cinema.printSystemState();
                    break;
                case 6:
                    cinema.sortAndPrintTickets();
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

    /* getting the ticket detail,add ticket to sysstem */
    private static void addTicket() {
        int id = readInt("Ticket id: ");
        if (cinema.findTicket(id) != null) {
            System.out.println("A ticket with id " + id + " already exists.");
            return;
        }
        String name =readText("Customer name: ");
        String movie=readText("Movie name: ");
        String seat =readText("Seat number (e.g. A21): ").toUpperCase();
        String showTime =readShowTime("Show time (HH:mm): ");

        Ticket ticket = new Ticket(id, name, movie, seat, showTime);
        cinema.addTicket(ticket);
        System.out.println("Added -> " + ticket);
    }

    /*reads a line of text and asks again if it is empty */
    private static String readText(String message) {
        while (true) {
            
            System.out.print(message);
            if (!scanner.hasNextLine()) {
                return "";
            }
            
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("This field cannot be empty.");
        }
    }

    /*show time and only accepts the same format*/
    private static String readShowTime(String message) {
        while (true) {
            String time = readText(message);
            if (time.isEmpty() || time.matches("([01][0-9]|2[0-3]):[0-5][0-9]")) {
                return time;
            }
            System.out.println("Please use the HH:mm format, for example 09:30 or 21:15.");
        }
    }

    /*this code block used for canceling a ticket by id*/
    private static void cancelTicket() {
        int id = readInt("Ticket id to cancel: ");
        Ticket ticket = cinema.findTicket(id);
        if (ticket == null) {
            System.out.println("There is no active ticket with id " + id + ".");
            return;
        }

        CancellationRecord record = new CancellationRecord(id, ticket.getCustomerName(), System.currentTimeMillis());
        cinema.addCancellationRecord(record);
        System.out.println("Cancelled -> " + ticket);
    }

    /* add customer who wants a seat at the end of the wait queue */
    private static void addWaitingCustomer() {
        int customerId =readInt("Customer id: ");
        String movie =readText("Movie name: ");
        cinema.addSeatRequest(new SeatRequest(customerId, movie, System.currentTimeMillis()));
        System.out.println("Customer " + customerId + " is now waiting for a seat in " + movie + ".");
    }
}
