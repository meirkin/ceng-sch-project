public class TicketList {
    private static class Node {     //private node class for data structure representation
        Ticket data;
        Node next;
        Node prev;

        Node(Ticket d){
            data = d;
            next = null;
            prev = null;
        }
    }


    private Node head;


    boolean isEmpty() {          //this method checks if the list is empty. returns "true" if it is
        return head == null;
    }


    void addTicket(Ticket t) {          //this method helps us add a new ticket to the end of the list
        Node newNode = new Node(t);     
        
        if (isEmpty()) {
            head = newNode;
            return;
        }

        Node currNode = head;
        while(currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode; 
        newNode.prev = currNode;       
    }
    
    void printList() {            //this method is used for printing the elements in the list
        if(isEmpty()) {
            System.out.println("List is empty!");
            return;
        }
        Node currNode = head;

        while(currNode != null) {
            System.out.println(currNode.data);
            currNode = currNode.next;
        }
        System.out.println();
    }


    void removeTicket(int id) {         //this method is used for removing the element in the list via Id
        Node currNode = head;

        if(isEmpty()) {
            System.out.println("List is empty so you cannot remove the Ticket with the ID: " + id);
            return;
        }

        while (currNode != null && currNode.data.getTicketId() != id ) {
            currNode = currNode.next;
        }

        if(currNode == null) {
            System.out.println("The ID you want to remove is not in the list! ");
            return;
        }
        
        if (currNode.prev == null) {       //if the removed ticket is the head  
            head = currNode.next;
        } else {                           //if it's in the middle or at the end
            currNode.prev.next = currNode.next;
        }

        if (currNode.next != null) {          
            currNode.next.prev = currNode.prev;
        }
        
    }

    
    Ticket findTicket(int id ) {         //this method helps finding the ticket in the list via Id
        Node currNode = head;
        
        if(isEmpty()) {
            System.out.println("List is empty!");
            return null;
        }

        while(currNode != null && currNode.data.getTicketId() != id) {
            currNode = currNode.next;
        }

        if(currNode == null) {
            System.out.println("The ID you want to find is not on the list!");
            return null;
        }

        return currNode.data;
    }
    

    public int getCount() {         //this method gives us the count of the tickets in a list
        Node temp = head;           //since it returns an integer, its better be used inside a printing function to see the actual number
        int count = 0;              
        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    public Ticket[] toArray() {     //this method copies all tickets from the list into an array so we can check or sort them easily without changing the list
        Ticket[] arr = new Ticket[getCount()];
        Node currNode = head;
        int i = 0;
        while (currNode != null) {
            arr[i++] = currNode.data;
            currNode = currNode.next;
        }
        return arr;
    }
}