package model;

public class SeatRequest {
    /*infos about the seat request */
    private int customerId;
    private String movieName;
    private long requestTime;

    /*creates new seat request*/
    public SeatRequest(int customerId, String movieName, long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
    }

    /*getters for seat request infos*/
    public int getCustomerId() {
        return customerId;
    }

    public String getMovieName() {
        return movieName;
    }

    public long getRequestTime() {
        return requestTime;
    }

    /*returns request info at one line */
    @Override
    public String toString() {
        return String.format("Request: customer %d, %s, requested at %d",
                customerId, movieName, requestTime);
    }
}
