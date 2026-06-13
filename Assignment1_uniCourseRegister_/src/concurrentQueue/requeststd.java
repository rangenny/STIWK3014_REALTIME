package concurrentQueue;

import java.util.concurrent.ConcurrentLinkedQueue;


public class requeststd { //create class
    // safe thread
    static ConcurrentLinkedQueue<String> requestId = new ConcurrentLinkedQueue<>();

    public static void main (String[] args){ //main method

        // add request into queue
        requestId.offer("S1001 add STIWK3014");
        requestId.offer("S1002 add STIW2024");
        requestId.offer("S1003 drop STIA1013");
        requestId.offer("S1004 add STQS1014");
        requestId.offer("S1005 update STID2024");

           // display peek in queue
        System.out.println("First in the queue is :" + requestId.peek());

        //process and remove request one by one until empty
        System.out.println("Processing request in FIFO order: ");
          while(!requestId.isEmpty()) {      // loop until queue empty
             String req = requestId.poll();      //remove+returnhead
             System.out.println("Processed: " + req);
        }
                System.out.println("Queue empty? " + requestId.isEmpty());
    }
}
