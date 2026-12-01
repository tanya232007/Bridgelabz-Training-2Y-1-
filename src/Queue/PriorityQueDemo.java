package Queue;

import java.util.PriorityQueue;

public class PriorityQueDemo {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        pq.add(5);
        pq.add(10);
        pq.add(30);
        while(!pq.isEmpty()){
            System.out.println(pq.poll());
        }

    }
}
