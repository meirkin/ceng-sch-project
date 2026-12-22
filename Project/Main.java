public class Main {
    public static void main(String[] args) {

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
    }
}
