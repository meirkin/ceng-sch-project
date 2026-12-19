/*
class LinkedList {
    private static class Node {     //eleman oluşturmak için kullanılan node classı
        int data;
        Node next;
        Node prev;

        Node(int d){
            data = d;
            next = null;
            prev = null;
        }
    }


    private Node head;


    boolean isEmpty() {     //listenin boş olup olmadığını kontrol ediyor
        return head == null;
    }


    void addLast(int data) {        //listeye eleman eklemek için kullanılıyor
                                //eleman listenin sonuna eklenir 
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
    void addFirst(int data) {
        Node newNode = new Node(data);
        if(isEmpty()) {
            head = newNode;
            return;
        }
        Node currNode = head;
        newNode.next = currNode;
        currNode.prev = newNode;
        head = newNode;
    }

    void display() {            //listedeki elemanları kontrol etme için kullanılır
        if(isEmpty()) {
            System.out.println("List is empty!");
            return;
        }
        Node currnNode = head;

        while(currnNode != null) {
            System.out.print(currnNode.data + " ");
            currnNode = currnNode.next;
        }
        System.out.println();
    }


    void revoke(int data) {         //listeden istenilen elemanın çıkarılması için kullanılır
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

    
    void search(int data) {         //aranan elemanın listede olup olmadığın kontrol etmek için kullanılır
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
    

    public int getCount() {         //listenin eleman sayısını öğrenmek için kullanılır.
        Node temp = head;           //print fonksiyonu olmadığı için System.out.println();
        int count = 0;              //içerisinde kullanmak gerekir
        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    void deleteList() {
        head = null;
    }
}
*/
/*
class Stack {
    private static class Node{
        int data;
        Node link;
        Node (int data){
            this.data = data;
        }
    }

    private Node top;
    
    //push()
    void push(int x) {
        Node newNode = new Node(x);
        newNode.link = top;
        top = newNode;
    }

    //pop()
    int pop() {
        if (isEmpty()) {
            System.out.println("Stack boş olduğu için herhangi bir data silinemedi!");
            return -1;
        }
        int poppedData = top.data;
        top = top.link;
        return poppedData;        
    }
    //isEmpty()
    boolean isEmpty() {
        return top == null;
    }

    //peek()
    int peek() {
        if (!isEmpty()) {
            return top.data;
        } else {
            System.out.println("Stack is emmpty!");
            return -1;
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
    
    //display()
    void display() {        
        if (isEmpty()) {
            System.out.println("Stack is empty!");
            return;
        }
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.link;
        }
        System.out.println();
    }

}
*/

class Queue {
    private static class Node{
        int data;
        Node next;
        Node(int data) {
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
    void enqueue(int data) {
        Node newNode = new Node(data);
        if(rear == null) {      //if queue is empty
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }
    //dequeue() //çıkarma (en baştan)
    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }
        int temp = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return temp;
    }
    //size()
    int size() {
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
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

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

    


}


public class ProjectTemplate{
    public static void main(String[] args){
        Queue sira1 = new Queue();

        sira1.enqueue(10);

        sira1.display();

        sira1.enqueue(11);
        sira1.enqueue(151);
        sira1.enqueue(12);
        sira1.enqueue(31);
        sira1.enqueue(2);
        sira1.enqueue(3);

        sira1.display();      

        sira1.dequeue();

        sira1.display();
        System.out.println("Size of the queue is: " + sira1.size());
        System.out.println("Front is: " + sira1.getFront());
        System.out.println("Rear is: " + sira1.getRear());


         
    }
}