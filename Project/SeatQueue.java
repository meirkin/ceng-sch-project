public class SeatQueue {
    private static class Node{
        SeatRequest data;
        Node next;
        Node(SeatRequest data) {
            this.data = data;
            next = null;
        }
    }
    private Node front, rear;
    
    
    //isEmpty()
    boolean isEmpty() {
        return front == null && rear == null;
    }

    //enqueue() //ekleme (en sondan) 
    public void enqueue(SeatRequest request ) {
        Node newNode = new Node(request);
        if(rear == null) {      //if queue is empty
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }
    //dequeue() //çıkarma (en baştan)
    public SeatRequest dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }
        SeatRequest temp = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return temp;
    }
    //size()
    public int size() {
        if (isEmpty()) {           
            return 0;
        }
        int count = 0;
        Node temp = front;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    //display()
    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        Node temp = front;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
        System.out.println();
    }
    
    /*
    //getFront()
    int getFront() {
        if(isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return front.data;
    }

    //getRear()
    int getRear() {
        if(isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        return rear.data;
    }
    */
    SeatRequest getFront() {
        if (isEmpty()) {
            return null;
        }
        return front.data;
    }

    public SeatRequest[] toArray() {        //this method returns all waiting requests as an array without removing them from the queue
        SeatRequest[] arr = new SeatRequest[size()];
        Node temp = front;
        int i = 0;
        while (temp != null) {
            arr[i++] = temp.data;
            temp = temp.next;
        }
        return arr;
    }


}