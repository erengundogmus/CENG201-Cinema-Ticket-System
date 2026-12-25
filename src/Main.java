import datastructures.CancellationStack;
import datastructures.SeatQueue;
import datastructures.TicketList;
import model.CancellationRecord;
import model.SeatRequest;
import model.Ticket;
import system.CinemaSystem;

/*test scenarios of each task*/
public class Main {

    public static void main(String[] args) {
        runTask1();
        System.out.println();
        runTask2();
        System.out.println();
        runTask3();
        System.out.println();
        runTask4();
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

    /*task 3:Add 5 cancellation records,pop 2 of them and print remainin stack*/
    private static void runTask3() {
        printHeader("TASK 3 - Cancelled Ticket Stack (Stack)");

        CancellationStack cancellations = new CancellationStack();
        cancellations.push(new CancellationRecord(101, "Eren Gündoğmuş", 3001));
        cancellations.push(new CancellationRecord(102, "Sümeyra ŞANLI", 3002));
        cancellations.push(new CancellationRecord(103, "Korhan Kuş", 3003));
        cancellations.push(new CancellationRecord(104, "İrem Şanlı", 3004));
        cancellations.push(new CancellationRecord(105, "Ali Veli", 3005));

        System.out.println("5 cancellation records added:");
        cancellations.printStack();


        System.out.println("\nMost recent cancellation (peek) -> " + cancellations.peek());

        /* last two cancellations are taken out first as lifo logic*/
        System.out.println("\nProcessing 2 records...");
        for (int i = 0; i < 2; i++) {
            CancellationRecord processed = cancellations.pop();
            System.out.println("Popped -> " + processed);
        }
        System.out.println("\nRemaining stack:");
        cancellations.printStack();
    }

    /*task 4:tickets, waiting queue and cancellations work together in one*/
    private static void runTask4() {
        printHeader("TASK 4 - Integrated Cinema Management System");

        CinemaSystem cinema = new CinemaSystem();

        cinema.addTicket(new Ticket(301, "Eren Gündoğmuş", "LOTR", "A12", "20:15"));
        cinema.addTicket(new Ticket(302, "Sümeyra ŞANLI", "Interstellar", "B05", "14:30"));
        cinema.addTicket(new Ticket(303, "Korhan Kuş", "Oppenheimer", "C21", "18:00"));
        cinema.addTicket(new Ticket(304, "İrem Şanlı", "Dune: Part Two", "A07", "11:45"));
        cinema.addTicket(new Ticket(305, "Ali Veli", "The Batman", "D14", "22:30"));
        cinema.addTicket(new Ticket(306, "Ayşe Demir", "LOTR", "A13", "20:15"));
        cinema.addTicket(new Ticket(307, "Mehmet Yıldız", "Interstellar", "B06", "14:30"));
        cinema.addTicket(new Ticket(308, "Zeynep Kaya", "Inception", "E03", "16:00"));
        cinema.addTicket(new Ticket(309, "Can Öztürk", "Oppenheimer", "C22", "18:00"));
        cinema.addTicket(new Ticket(310, "Elif Arslan", "Dune: Part Two", "A08", "11:45"));
        System.out.println("10 tickets added:");
        cinema.printTickets();


        cinema.addSeatRequest(new SeatRequest(401, "LOTR", 4001));
        cinema.addSeatRequest(new SeatRequest(402, "Inception", 4002));
        cinema.addSeatRequest(new SeatRequest(403, "The Batman", 4003));
        cinema.addSeatRequest(new SeatRequest(404, "Interstellar", 4004));
        cinema.addSeatRequest(new SeatRequest(405, "Dune: Part Two", 4005));
        System.out.println("\n5 seat requests added:");
        cinema.printSeatQueue();

        /* each cancellation goes on the stack and tickets leave active list*/
        System.out.println("\nAdding 2 cancellation records...");
        Ticket cancelled = cinema.addCancellationRecord(new CancellationRecord(306, "Ayşe Demir", 5001));
        System.out.println("Cancelled -> " + cancelled);
        cancelled = cinema.addCancellationRecord(new CancellationRecord(309, "Can Öztürk", 5002));
        System.out.println("Cancelled -> " + cancelled);

        /* first four customers in the queue gets ticket fifth one waits*/
        System.out.println("\nProcessing 4 seat requests...");
        for (int i = 0; i < 4; i++) {
            cinema.processWaitingCustomer();
        }

        
        System.out.println("\nFinal system state:");
        cinema.printSystemState();

        System.out.println();
        cinema.sortAndPrintTickets();
    }
}
