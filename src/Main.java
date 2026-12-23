import datastructures.SeatQueue;
import datastructures.TicketList;
import model.SeatRequest;
import model.Ticket;

/*test scenarios of each task*/
public class Main {

    public static void main(String[] args) {
        runTask1();
        System.out.println();
        runTask2();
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

    /* task2:add 8 seat requests, process 3 of them and print remaining queue*/
    private static void runTask2() {
        printHeader("TASK 2 - Seat Waiting Queue (Queue)");

        SeatQueue queue = new SeatQueue();
        queue.enqueue(new SeatRequest(201, "LOTR", 1001));
        queue.enqueue(new SeatRequest(202, "Interstellar", 1002));
        queue.enqueue(new SeatRequest(203, "Oppenheimer", 1003));
        queue.enqueue(new SeatRequest(204, "LOTR", 1004));
        queue.enqueue(new SeatRequest(205, "Dune: Part Two", 1005));
        queue.enqueue(new SeatRequest(206, "The Batman", 1006));
        queue.enqueue(new SeatRequest(207, "Interstellar", 1007));
        queue.enqueue(new SeatRequest(208, "LOTR", 1008));

        System.out.println("8 seat requests added:");
        queue.printQueue();


        /*the first three customers fifo */
        System.out.println("\nProcessing 3 requests...");
        for (int i =0; i <3; i++) {
            SeatRequest processed =queue.dequeue();
            System.out.println("Processed -> " + processed);
        }

        System.out.println("\nRemaining queue:");
        queue.printQueue();
    }
}
