package system;

import datastructures.CancellationStack;
import datastructures.SeatQueue;
import datastructures.TicketList;
import model.CancellationRecord;
import model.SeatRequest;
import model.Ticket;

/*bringing ticket list,the seat queue,cancellation stack in one*/
public class CinemaSystem {


    private TicketList tickets;
    private SeatQueue seatQueue;
    private CancellationStack cancellations;

    /*id and seat counters for tickets given to customers from the waiting queue */
    private int nextTicketId = 901;
    private int nextSeatNumber = 1;


    public CinemaSystem() {
        tickets = new TicketList();
        seatQueue = new SeatQueue();
        cancellations = new CancellationStack();
    }

    /* New ticket to active reservations */
    public void addTicket(Ticket ticket) {
        tickets.addTicket(ticket);
    }

    /*adds a customer to end of seat waiting queue*/
    public void addSeatRequest(SeatRequest request) {
        seatQueue.enqueue(request);
    }

    /*saves cancelllation on the stack and removes that ticket from active reservations,returns the removed ticket*/
    public Ticket addCancellationRecord(CancellationRecord record) {
        cancellations.push(record);
        return tickets.removeTicket(record.getTicketId());
    }

    /*Takes the first customer from the waiting queue and gives them a new ticket for same movie.*/
    public Ticket processWaitingCustomer() {
        SeatRequest request =seatQueue.dequeue();
        if (request == null) {
            System.out.println("There are no waiting customers.");
            return null;
        }



        Ticket sameMovie = tickets.findTicketByMovie(request.getMovieName());
        if (sameMovie == null) {
            System.out.println("Customer " + request.getCustomerId() + " left the queue, there is no show for "
                    + request.getMovieName() + ".");
            return null;
        }


        Ticket newTicket = new Ticket(nextTicketId, "Customer " + request.getCustomerId(),
                request.getMovieName(), "W" + nextSeatNumber, sameMovie.getShowTime());
        nextTicketId++;
        nextSeatNumber++;
        tickets.addTicket(newTicket);
        System.out.println("Customer " + request.getCustomerId() + " got a seat -> " + newTicket);
        return newTicket;
    }

    /*print active ticket reservations with linked list*/
    public void printTickets() {
        System.out.println("--- Active Tickets (Linked List) ---");
        tickets.printList();
    }

    /*print the customers waiting for a seat as queue */
    public void printSeatQueue() {
        System.out.println("--- Seat Waiting Queue (Queue) ---");
        seatQueue.printQueue();
    }

    /*prints the cancellation history as stack (most recent first)*/
    public void printCancellations() {
        System.out.println("--- Cancellation Records (Stack) ---");
        cancellations.printStack();
    }


    /*printing all system state*/
    public void printSystemState() {
        printTickets();
        System.out.println();
        printSeatQueue();
        System.out.println();
        printCancellations();
    }

    /*sorting active tickets by showtime*/
    public void sortAndPrintTickets() {
        tickets.sortByShowTime();
        System.out.println("--- Tickets Sorted by Show Time (Insertion Sort) ---");
        tickets.printList();
    }

    /*find an active ticket by ıd*/
    public Ticket findTicket(int id) {
        return tickets.findTicket(id);
    }
}
