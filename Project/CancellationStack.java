public class CancellationStack {
    private static class Node{
        CancellationRecord data;
        Node link;
        Node (CancellationRecord data){
            this.data = data;
        }
    }

    private Node top;
    
    //push()
    void push(CancellationRecord record ) {
        Node newNode = new Node(record);
        newNode.link = top;
        top = newNode;
    }

    //pop()
    CancellationRecord pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty, cannot pop any record!");
            return null;
        }
        CancellationRecord poppedData = top.data;
        top = top.link;
        return poppedData;        
    }
    //isEmpty()
    boolean isEmpty() {
        return top == null;
    }

    //peek()
    CancellationRecord peek() {
        if (!isEmpty()) {
            return top.data;
        } else {
            System.out.println("Stack is empty!");
            return null;
        } 
            
        
    }
    
    //size()
    int size() {
        int counter = 0;
        Node temp = top;
        while (temp != null) {
            counter++;
            temp = temp.link;

        }
        return counter;
    }
    
    //printStack()
    void printStack() {        
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        Node temp = top;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.link;
        }
        System.out.println();
    }

    public CancellationRecord[] toArray() {         //this method returns all cancellation records as an array from top to bottom without popping(removing) them
        CancellationRecord[] arr = new CancellationRecord[size()];
        Node temp = top;
        int i = 0;
        while (temp != null) {
            arr[i++] = temp.data;
            temp = temp.link;
        }
        return arr;
    }

}