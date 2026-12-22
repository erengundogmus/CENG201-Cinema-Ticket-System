package model;

/*keep info of a cancelled ticekt*/
public class CancellationRecord {
    private int ticketId;
    private String customerName;
    private long cancellationTime;

    /*create a new cancellation record*/
    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
    }

    /*getters for info*/
    public int getTicketId() {
        return ticketId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public long getCancellationTime() {
        return cancellationTime;
    }

    @Override
    public String toString() {
        return String.format("Cancelled ticket %d: %s, cancelled at %d",
                ticketId, customerName, cancellationTime);
    }
}
