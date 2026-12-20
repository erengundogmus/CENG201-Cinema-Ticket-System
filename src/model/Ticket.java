package model;

/*represents a single ticket reservation in the cinema*/
public class Ticket {
    /*infos about ticket */
    private int ticketId;
    private String customerName;
    private String movieName;
    private String seatNumber;
    private String showTime; 

    /*creates a new ticket with given reservation details */
    public Ticket(int ticketId, String customerName, String movieName, String seatNumber, String showTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;
    }
}
