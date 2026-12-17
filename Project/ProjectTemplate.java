class LinkedList {
    private static class Node {
        int data;
        Node next;
        Node prev;

        Node(int d){
            data = d;
            next = null;
            prev = null;
        }
    }


    Node head;


    boolean isEmpty() {
        return head == null;
    }


    void add(int data) {
        Node newNode = new Node(data);
        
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

    void displayList() {
        Node currnNode = head;

        if(isEmpty()) {
            System.out.println("List is empty!");
            return;
        }

        while(currnNode != null) {
            System.out.print(currnNode.data + " ");
            currnNode = currnNode.next;
        }
        System.out.println();
    }

    void revoke(int data) {
        Node currNode = head;

        if(isEmpty()) {
            System.out.println("List is empty so you cannot remove the node with the data " + data);
            return;
        }

        while ( currNode != null && currNode.data != data ) {
            currNode = currNode.next;
        }

        if(currNode == null) {
            System.out.println("The data you want to remove is not in the list! ");
            return;
        }
        
        if (currNode.prev == null) {          // silinen düğüm head ise
            head = currNode.next;
        } else {
            currNode.prev.next = currNode.next;
        }

        if (currNode.next != null) {          // silinen düğüm son eleman değilse
            currNode.next.prev = currNode.prev;
        }
        
    }

    
    void search(int data) {
    Node currNode = head;
    int index = 1;

    if(isEmpty()) {
        System.out.println("List is empty!");
        return;
    }

    while(currNode != null && currNode.data != data) {
        currNode = currNode.next;
        index++;
    }

    if(currNode == null) {
        System.out.println("The data you want to find is not on the list!");
        return;
    }

    System.out.println("The data: " + data + " is found at index: " + index);
    }
    
    

}



public class ProjectTemplate{
    public static void main(String[] args){

        LinkedList liste1 = new LinkedList(); 

        liste1.add(10);
        liste1.add(8);
        liste1.add(1);
        liste1.add(4);
        liste1.add(578);
        liste1.add(14);
        System.out.println("---Your List---");
        liste1.displayList();

        //deneme1234

        
        
    }
}