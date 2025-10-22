import java.util.Scanner;

// Name:		 Stephanie Zuniga Lora
// Class:	     CS 3305/Section02
// Term:		 Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   5
// IDE Name:	 IntelliJ
public class TestQueue {
    public static void main (String[]args){
        Scanner sc = new Scanner(System.in);
        Queue<Integer> myQueue = new Queue<>();
        int option;
        boolean running = true;

      while(running){
          System.out.print("""
                  \n--------MAIN MENU--------
                  1 – Enqueue element
                  2 – Dequeue element
                  3 – Get front element
                  4 – get queue size
                  5 – Is Empty queue?
                  6 - Print queue
                  7 - Exit program
                 \s
                  Enter option number:\s""");
                option = sc.nextInt();
                if (option>7||option<0){
                    System.out.println("Invalid Option. Try Again.");
                }
          switch (option){
              case 1:
                  System.out.println("\n----Method enqueue()----");
                  System.out.print("Enter Element:");
                  int input= sc.nextInt();
                  System.out.print("Queue before enqueue: ");
                  if (myQueue.isEmpty()){
                      System.out.print("Queue is empty.");
                  }
                  else{
                      myQueue.printQueue();
                  }
                  System.out.println();
                  myQueue.enqueue(input);
                  System.out.print("Queue after enqueue: ");
                  myQueue.printQueue();
                  System.out.println();
                  break;
              case 2:
                  System.out.println("\n----Method dequeue()----");
                  if (myQueue.isEmpty()){
                      System.out.println("Queue is empty.");
                  }
                  else{
                      System.out.print("Queue before dequeue: ");
                      myQueue.printQueue();
                      myQueue.dequeue();
                      System.out.println();
                      System.out.print("Queue after dequeue: ");
                      myQueue.printQueue();
                      System.out.println();
                  }
                  break;
              case 3:
                  System.out.println("\n----Method front()----");
                  System.out.print("Queue: ");
                  if(myQueue.isEmpty()){
                      System.out.println("\nQueue is empty.");
                  }
                  else {
                      myQueue.printQueue();
                      System.out.print("\nFront Element: "+myQueue.front());
                  }
                  break;
              case 4:
                  System.out.println("\n----Method size()----");
                  System.out.print("Queue: ");
                  myQueue.printQueue();
                  System.out.println("\nQueue Size: "+myQueue.size());
                  break;
              case 5:
                  System.out.println("\n----Method isEmpty()----");
                  System.out.print("Queue: ");
                  myQueue.printQueue();
                  if (myQueue.isEmpty()) {
                      System.out.println("\nYes, queue is empty.");
                  }
                  else{
                      System.out.println("\nNo, queue is not empty.");
                  }
                  break;
              case 6:
                  System.out.println("\n----Method printQueue()----");
                  if (myQueue.isEmpty()){
                      System.out.println("Queue is empty.");
                  }
                  else {
                      System.out.print("Queue: ");
                      myQueue.printQueue();
                      System.out.println();
                  }
                  break;
              case 7:
                  running = false;
                  break;
          }

      }
        System.out.println("Exiting Program....");
    }
}
