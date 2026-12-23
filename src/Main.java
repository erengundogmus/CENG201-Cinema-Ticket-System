import datastructures.TicketList;
import model.Ticket;

/*test scenarios of each task*/
public class Main {

    public static void main(String[] args) {
        runTask1();
    }

    /*task 1:add 5 tickets, remove one, search one and print the final list*/
    private static void runTask1() {
        printHeader("TASK 1 - Ticket Reservation List (Linked List)");

        TicketList tickets = new TicketList();
        tickets.addTicket(new Ticket(101, "Eren Gündoğmuş", "LOTR", "A12", "14:30"));
        tickets.addTicket(new Ticket(102, "Sümeyra ŞANLI", "Interstellar", "B05", "17:00"));
        tickets.addTicket(new Ticket(103, "Korhan Kuş", "Oppenheimer", "C21", "20:15"));
        tickets.addTicket(new Ticket(104, "İrem Şanlı", "Dune: Part Two", "A07", "16:45"));
        tickets.addTicket(new Ticket(105, "Ali Veli", "The Batman", "D14", "21:30"));
        System.out.println("5 tickets added:");
        tickets.printList();


        int removeId = 103;
        System.out.println("\nRemoving ticket " + removeId + "...");
        Ticket removed =tickets.removeTicket(removeId);
        if (removed != null) {
            System.out.println("Removed -> " + removed);
        } else {
            System.out.println("Ticket " + removeId + " was not found.");
        }

        int searchId =104;
        System.out.println("\nSearching for ticket " + searchId + "...");
        Ticket found = tickets.findTicket(searchId);
        if (found != null) {
            System.out.println("Found -> " + found);
        } else {
            System.out.println("Ticket " + searchId + " was not found.");
        }

        System.out.println("\nFinal list:");
        tickets.printList();
    }


    private static void printHeader(String title) {
        System.out.println("============================================================");
        System.out.println(title);
        System.out.println("============================================================");
    }
}
