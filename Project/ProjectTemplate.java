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


    Node head;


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

    void displayList() {            //listedeki elemanları kontrol etme için kullanılır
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



public class ProjectTemplate{
    public static void main(String[] args){

        
      
         
    }
}