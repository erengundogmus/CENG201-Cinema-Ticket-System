package system;

import datastructures.CancellationStack;
import datastructures.SeatQueue;
import datastructures.TicketList;
import model.SeatRequest;
import model.Ticket;

/*bringing ticket list,the seat queue,cancellation stack in one*/
public class CinemaSystem {


    private TicketList tickets;
    private SeatQueue seatQueue;
    private CancellationStack cancellations;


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
}
