package Queue;

import java.util.PriorityQueue;

public class QueuePriority {

    public static void main(String[] args) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(10);
        pq.add(20);
        pq.add(30);
        pq.add(40);

        System.out.println("Before Deletion: "+pq);
        pq.remove(20);

        System.out.println("After Deletion: "+pq);
    }
}
