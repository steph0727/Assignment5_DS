// Name:		 Stephanie Zuniga Lora
// Class:	     CS 3305/Section02
// Term:		 Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   5
// IDE Name:	 IntelliJ

public class Queue <E> {
    // First in First out
    private class Node{
        E data; // stores data of type E
        Node next;
        Node(E data){
            this.data = data;// sets data
        }
    }
    private Node front;// points to the front
    private Node end;// point to the end
    private int size;// stores the size

    Queue(){
        front= null;
        end = null;
        size= 0;
    }
    //T adds data of type e to our Queue
    public void enqueue (E e){
       Node node = new Node(e);
       if (front == null){//checks if front is null
           front = node;// if yes then front is now the new node
           end = node;// end is also the new node
           size++;// size increases by 1
           return;
       }
      else
          end.next = node;// if front isn't null then end.next points to the new node while front is still the previous made node
      end = node;// end is now the new node
          size ++;//size increases by 1
    }
    //removes the front node by making it point to the next
    public void dequeue(){
        front = front.next;
        size--;

    }
    // returns the data in the front node
    public E front(){
        E info = front.data;
        return info;
    }
    // returns the size of the Queue
    public int size(){
     return size;
    }
    // checks to see if the Queue is empty
    public boolean isEmpty(){
        if (front==null){
            return true; // if front is null then the list is empty and returns true
        }
        return false;
    }
    // prints all nodes data in the queue
    public void printQueue(){
        Node current = front;// makes an instance of the front, so we don't change the original data
        while (current != null){// runs as long as there is a front node
            System.out.print(current.data+" ");// prints the nodes data
            current = current.next;// moves the front pointer to the next node
        }

    }


}
