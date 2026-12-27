public class CancellationRecord {
    private int ticketId;           //id to manage the Tickets
    private String customerName;    //customer's name
    private long cancellationTime;  //holds the time of the ticket(s) cancellation 

    //constructor for assigning the values
    public CancellationRecord(int ticketId, String customerName, long cancellationTime) {
        this.ticketId = ticketId;
        this.customerName = customerName;
        this.cancellationTime = cancellationTime;
    }

    //getter methods to access the private variables
    public int getTicketId()          {return ticketId;}
    public String getCustomerName()   {return customerName;}
    public long getCancellationTime() {return cancellationTime;}

    //this method helps us to print the variables like a list or table
    //its used to make it visually more appealing
    @Override
    public String toString() {
        return "Ticket ID: " + ticketId
                + " | Customer: " + customerName
                + " | Cancellation Time: " + cancellationTime;
    }
    

}
