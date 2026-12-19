//PriorityQueue gives priority based on priority order.
//Smallest number has the highest priority.

import java.util.*;

public class PriorityQueuePractice
{
    public static void main(String[] args) {
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.add(50);
        pq.add(10);
        pq.add(40);
        pq.add(20);

        System.out.println(pq);

        System.out.println(pq.peek());
        pq.poll();
        System.out.println(pq);
    }
}