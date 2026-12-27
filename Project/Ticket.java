public class Ticket {
    private int ticketId ;           //id to manage the Tickets
    private String customerName;     //customer's name
    private String movieName;        //holds movie name
    private String seatNumber;       //seat number
    private String showTime;         //time of the show

    //constructor for assigning the values
    public Ticket(int ticketId , String customerName, String movieName, String seatNumber, String showTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.movieName = movieName;
        this.seatNumber = seatNumber;
        this.showTime = showTime;        
    }

    //these getter methods help us access the private variables
    public int getTicketId() {return ticketId;}
    public String getCustomer() {return customerName;}
    public String getMovieName() {return movieName;}
    public String getSeatNumber() {return seatNumber;}
    public String getShowTime() {return showTime;}
    
    //this method helps us to print the variables like a list or table
    //its used to make it visually more appealing 
    @Override
    public String toString() {
        return "ID: " + ticketId
                + " | Customer: " + customerName
                + " | Movie: " + movieName
                + " | Seat: " + seatNumber
                + " | Show Time: " + showTime;
    }

    
}
