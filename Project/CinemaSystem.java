public class CinemaSystem {
    private TicketList ticketList;                  //holds the active tickets in a linked list
    private SeatQueue seatQueue;                    //holds the waiting seat requests (FIFO)
    private CancellationStack cancellationStack;    //holds the cancelled ticket records (LIFO)
    private int nextTicketId;                       //keeps track of the next available ticket id
    private int nextCustomerId;                     //keeps track of the next available customer id
    private int processedRequestCount;              //counts how many waiting requests were processed

    //constructor for creating the data structures and setting assigning values
    public CinemaSystem() {
        ticketList = new TicketList();
        seatQueue = new SeatQueue();
        cancellationStack = new CancellationStack();
        nextTicketId = 1;
        nextCustomerId = 1;
        processedRequestCount = 0;
    }

    // --- Core management methods ---

    //this method checks if the ticket is null or the id is already in use
    //adds new ticket accordingly
    public boolean addTicket(Ticket ticket) {
        if (ticket == null) {
            return false;
        }

        //checks via toArray so findTicket doesnt print "not found" messages
        Ticket[] existing = ticketList.toArray();
        for (int i = 0; i < existing.length; i++) {
            if (existing[i].getTicketId() == ticket.getTicketId()) {
                return false;
            }
        }

        //updates nextTicketId so automatic ids dont clash with manual ones
        ticketList.addTicket(ticket);
        if (ticket.getTicketId() >= nextTicketId) {
            nextTicketId = ticket.getTicketId() + 1;
        }
        return true;
    }

    //adds a seat request to the end of the waiting queue
    public boolean addSeatRequest(SeatRequest request) {
        if (request == null) {
            return false;
        }
        //updates nextCustomerId to avoid duplication
        seatQueue.enqueue(request);
        if (request.getCustomerId() >= nextCustomerId) {
            nextCustomerId = request.getCustomerId() + 1;
        }
        return true;
    }

    //pushes a cancellation record directly onto the stack
    public boolean addCancellationRecord(CancellationRecord record) {
        if (record == null) {
            return false;
        }
        cancellationStack.push(record);
        return true;
    }

    //finds a ticket by id, removes it from the list and pushes it to the cancellation stack
    public CancellationRecord cancelTicket(int ticketId) {
        Ticket target = ticketList.findTicket(ticketId);
        if (target == null) {
            return null;
        }

        ticketList.removeTicket(ticketId);
        CancellationRecord record = new CancellationRecord(
                target.getTicketId(),
                target.getCustomer(),
                System.currentTimeMillis()
        );
        cancellationStack.push(record);
        return record;
    }

    //removes the next waiting customer from the queue and updates the counter
    public SeatRequest processWaitingCustomer() {
        SeatRequest processed = seatQueue.dequeue();
        if (processed != null) {
            processedRequestCount++;
        }
        return processed;
    }

    //overloaded version for the ui, turns the next waiting request directly into a ticket
    public Ticket processWaitingCustomer(String seatNumber, String showTime) {
        SeatRequest next = seatQueue.getFront();
        if (next == null || seatNumber == null || showTime == null
                || isSeatTaken(next.getMovieName(), seatNumber, showTime)) {
            return null;
        }

        SeatRequest processed = processWaitingCustomer();
        Ticket newTicket = new Ticket(
                nextTicketId++,
                "Customer " + processed.getCustomerId(),
                processed.getMovieName(),
                seatNumber,
                showTime
        );
        ticketList.addTicket(newTicket);
        return newTicket;
    }

    //this method sorts the active tickets by showTime ("HH:mm") using insertion sort
    //copies the list into an array so we can sort without changing the original list
    public Ticket[] sortTickets() {
        Ticket[] tickets = ticketList.toArray();
        for (int i = 1; i < tickets.length; i++) {
            Ticket key = tickets[i];
            int j = i - 1;
            while (j >= 0 && tickets[j].getShowTime().compareTo(key.getShowTime()) > 0) {
                tickets[j + 1] = tickets[j];
                j--;
            }
            tickets[j + 1] = key;
        }
        return tickets;
    }

    //prints the sorted tickets, remaining queue and cancellation stack 
    public void printSystemState() {
        System.out.println("=== SORTED TICKETS (" + ticketList.getCount() + ") ===");
        Ticket[] sorted = sortTickets();
        if (sorted.length == 0) {
            System.out.println("List is empty!");
        } else {
            for (int i = 0; i < sorted.length; i++) {
                System.out.println(sorted[i]);
            }
        }

        System.out.println("\n=== SEAT WAITING QUEUE (" + seatQueue.size() + ") ===");
        seatQueue.printQueue();

        System.out.println("=== CANCELLED TICKET STACK (" + cancellationStack.size() + ") ===");
        cancellationStack.printStack();
    }

    // --- Helper methods for UI ---

    //finds and returns a ticket by its id
    public Ticket findTicket(int ticketId) {
        return ticketList.findTicket(ticketId);
    }

    //shows the front request or top cancellation without removing them
    public SeatRequest peekNextRequest() {
        return seatQueue.getFront();
    }

    public CancellationRecord peekLastCancellation() {
        return cancellationStack.peek();
    }

    //removes and returns the last cancellation record from the stack
    public CancellationRecord popLastCancellation() {
        return cancellationStack.pop();
    }

    //these methods return arrays of the structures so the ui can display them easily
    public Ticket[] getAllTickets() {
        return ticketList.toArray();
    }

    public SeatRequest[] getAllSeatRequests() {
        return seatQueue.toArray();
    }

    public CancellationRecord[] getAllCancellations() {
        return cancellationStack.toArray();
    }

    //getter methods for counts, ids and empty checks
    public int getTicketCount() {
        return ticketList.getCount();
    }

    public int getQueueSize() {
        return seatQueue.size();
    }

    public int getCancellationCount() {
        return cancellationStack.size();
    }

    public int getProcessedRequestCount() {
        return processedRequestCount;
    }

    public int getNextTicketId() {
        return nextTicketId;
    }

    public int getNextCustomerId() {
        return nextCustomerId;
    }

    public boolean isQueueEmpty() {
        return seatQueue.isEmpty();
    }

    public boolean isStackEmpty() {
        return cancellationStack.isEmpty();
    }

    //checks if a seat is already taken for the same movie and show time
    public boolean isSeatTaken(String movieName, String seatNumber, String showTime) {
        if (movieName == null || seatNumber == null || showTime == null) {
            return false;
        }
        Ticket[] tickets = ticketList.toArray();
        for (int i = 0; i < tickets.length; i++) {
            Ticket t = tickets[i];
            if (t.getMovieName().equalsIgnoreCase(movieName)
                    && t.getSeatNumber().equalsIgnoreCase(seatNumber)
                    && t.getShowTime().equals(showTime)) {
                return true;
            }
        }
        return false;
    }
}