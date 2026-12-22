public class SeatRequest {
    private int customerId;
    private String movieName;
    private long requestTime;

    public SeatRequest(int customerId, String movieName, long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
    }
    
    public int getCustomerId() {return customerId;}
    public String getMovieName() {return movieName;}
    public long getRequestTime() {return requestTime;}

    @Override
    public String toString() {
        return "Customer ID: " + customerId
                + " | Movie: " + movieName
                + " | Request Time: " + requestTime;
    }
    
    
}
