public class SeatRequest {
    private int customerId;         //holds customer id for the management
    private String movieName;       //movie name
    private long requestTime;       //holds the time when the request happened

    //constructor for assigning the values
    public SeatRequest(int customerId, String movieName, long requestTime) {
        this.customerId = customerId;
        this.movieName = movieName;
        this.requestTime = requestTime;
    }
    
    //getter methods to reach the private variables
    public int getCustomerId()   {return customerId;}
    public String getMovieName() {return movieName;}
    public long getRequestTime() {return requestTime;}

    //this method helps us to print the variables like a list or table
    //its used to make it visually more appealing 
    @Override
    public String toString() {
        return "Customer ID: " + customerId
                + " | Movie: " + movieName
                + " | Request Time: " + requestTime;
    }
    
    
}
