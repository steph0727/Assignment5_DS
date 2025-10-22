// Class:	     CS 3305/Section02
// Term:		 Fall 2025
// Instructor:   Maxwell Bradley
// Assignment:   5
// IDE Name:	 IntelliJ
import java.sql.Array;

import java.util.Scanner;

public class RadixSort {
    public static int countDigits(int num){
        if (num == 0){
            return 1;
        }
        int count = 0;
        while (num >0){
            num/=10;
            count ++;
        }
        return count;
    }

    // extracts the digit based on its position
    public static int extractDigit(int num, int position){
        for(int i = 1; i<position; i++){
            num/=10;
        }
        return num%10;
    }

    // sorts the array by using 10 queues
    public static void radixSort(int[]array){
        Queue <Integer>[] Q = new Queue[10];

        for (int i= 0 ; i<10; i++){
            Q[i] = new Queue<>();
        }
        int maxDigits = 0;
        for (int i = 0; i< array.length; i++){
            int digits  = countDigits(array[i]);
            if (digits > maxDigits) {
                maxDigits = digits;
            }
        }

        // sort by each digit position
        for (int pos = 1; pos <= maxDigits; pos++) {// distribute elements into queues based on current digit
            for (int i = 0; i < array.length; i++) {
                int digit = extractDigit(array[i], pos);
                Q[digit].enqueue(array[i]);
            }

            // collects elements back from queues into array
            int index = 0;
            for (int i = 0; i < 10; i++) {
                while (!Q[i].isEmpty()) {
                    array[index++] = Q[i].front();  // get the value first
                    Q[i].dequeue();               // then remove it
                }

    }}}

    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        int [] inputs = new int[0];

        while(running){
            System.out.print("""
                    \n---------------MAIN MENU---------------
                    1 – Read array size
                    2 – Read array values
                    3 – Run Radix Sort and print outputs
                    4 – Exit program
                    \s
                    Enter option number:\s""");
            int option = sc.nextInt();
            if (option<0||option>4){
                System.out.println("Invalid option, try again.");
            }
            switch(option){
                case 1:
                    System.out.print("Enter Array Size: ");
                    int arraySize = sc.nextInt();
                    inputs = new int [arraySize];
                    break;
                case 2:
                    if (inputs.length == 0){
                        System.out.println("You have not set Array Size.");
                        break;
                    }
                    else{
                        for (int i = 0; i<inputs.length; i++){
                            int number = i+1;
                            System.out.print("Input "+number+": ");
                            int input = sc.nextInt();
                            if (input<0){
                                System.out.println("Input invalid, must be positive.");
                                i--;
                            }
                            else{
                                inputs[i] = input;
                            }
                        }
                    }
                    break;
                case 3:
                    System.out.print("Array values before sorting:  ");
                    for (int i=0; i<inputs.length;i++){
                        System.out.print(inputs[i]+", ");
                    }
                    System.out.println();
                    radixSort(inputs);
                    System.out.print("Array values after sorting: "  );
                    for (int i = 0; i < inputs.length; i++) {
                        System.out.print(inputs[i]);
                        if (i < inputs.length - 1) System.out.print(", ");
                    }
                    System.out.println();

                    break;
                case 4:
                    running = false;
                    break;}}}

}
