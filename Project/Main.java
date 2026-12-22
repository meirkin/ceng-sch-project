public class Main {
    public static void main(String[] args) {
        /*
        //--------Test for Task 1--------

        System.out.println("=== TASK 1: TICKET RESERVATION LIST ===");

        TicketList ticketList = new TicketList();

        // 1. Add 5 tickets
        ticketList.addTicket(new Ticket(101, "Deniz Kaya", "Interstellar", "A12", "18:30"));
        ticketList.addTicket(new Ticket(102, "Mert Demir", "Inception", "B04", "14:15"));
        ticketList.addTicket(new Ticket(103, "Ece Aydin", "Dune: Part Two", "C07", "21:00"));
        ticketList.addTicket(new Ticket(104, "Kerem Yilmaz", "The Matrix", "A05", "16:45"));
        ticketList.addTicket(new Ticket(105, "Selin Arslan", "Oppenheimer", "D11", "20:00"));

        System.out.println("\n--- Initial List (" + ticketList.getCount() + " tickets) ---");
        ticketList.printList();

        // 2. Remove 1 ticket by ID
        System.out.println("--- Removing Ticket ID: 103 ---");
        ticketList.removeTicket(103);

        // 3. Search 1 ticket by ID
        System.out.println("\n--- Searching Ticket ID: 102 ---");
        Ticket found = ticketList.findTicket(102);
        if (found != null) {
            System.out.println("Found -> " + found);
        }

        // 4. Print the final list
        System.out.println("\n--- Final List (" + ticketList.getCount() + " tickets) ---");
        ticketList.printList();
        */        
        /*
        // --- Test for Task 2 ---
        System.out.println("\n=== TASK 2: SEAT WAITING QUEUE ===");

        SeatQueue seatQueue = new SeatQueue();

        // 1. Add 8 seat requests
        seatQueue.enqueue(new SeatRequest(201, "Interstellar", 1001L));
        seatQueue.enqueue(new SeatRequest(202, "Inception", 1002L));
        seatQueue.enqueue(new SeatRequest(203, "Dune: Part Two", 1003L));
        seatQueue.enqueue(new SeatRequest(204, "The Matrix", 1004L));
        seatQueue.enqueue(new SeatRequest(205, "Oppenheimer", 1005L));
        seatQueue.enqueue(new SeatRequest(206, "Interstellar", 1006L));
        seatQueue.enqueue(new SeatRequest(207, "Inception", 1007L));
        seatQueue.enqueue(new SeatRequest(208, "Dune: Part Two", 1008L));

        System.out.println("\n--- Initial Queue (Size: " + seatQueue.size() + ") ---");
        seatQueue.printQueue();

        // 2. Process (dequeue) 3 requests
        System.out.println("--- Processing 3 Requests (FIFO) ---");
        for (int i = 0; i < 3; i++) {
            SeatRequest processed = seatQueue.dequeue();
            if (processed != null) {
                System.out.println("Processed -> " + processed);
            }
        }

        // 3. Print the remaining queue
        System.out.println("\n--- Remaining Queue (Size: " + seatQueue.size() + ") ---");
        seatQueue.printQueue();
        */
        /*
        // --- Test for Task 3 ---
        System.out.println("\n=== TASK 3: CANCELLED TICKET STACK ===");

        CancellationStack cancellationStack = new CancellationStack();

        // 1. Push 5 cancellation records
        cancellationStack.push(new CancellationRecord(101, "Deniz Kaya", 2001L));
        cancellationStack.push(new CancellationRecord(102, "Mert Demir", 2002L));
        cancellationStack.push(new CancellationRecord(103, "Ece Aydin", 2003L));
        cancellationStack.push(new CancellationRecord(104, "Kerem Yilmaz", 2004L));
        cancellationStack.push(new CancellationRecord(105, "Selin Arslan", 2005L));

        System.out.println("\n--- Initial Stack (Size: " + cancellationStack.size() + ") ---");
        cancellationStack.printStack();

        // Peek at the top record without removing it
        CancellationRecord topRecord = cancellationStack.peek();
        if (topRecord != null) {
            System.out.println("Top (peek) -> " + topRecord);
        }

        // 2. Pop 2 records
        System.out.println("\n--- Processing 2 Cancellations (LIFO) ---");
        for (int i = 0; i < 2; i++) {
            CancellationRecord popped = cancellationStack.pop();
            if (popped != null) {
                System.out.println("Popped -> " + popped);
            }
        }

        // 3. Print the remaining stack
        System.out.println("\n--- Remaining Stack (Size: " + cancellationStack.size() + ") ---");
        cancellationStack.printStack();
        */


    }
}
