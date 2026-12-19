//Deque = Double Ended Queue.
//We can add and remove element from both ends.

import java.util.*;

public class Deque1{
    public static void main(String[] args) {
        
        Deque<Integer> dq = new LinkedList<>();

        dq.addFirst(10);
        dq.addLast(20);
        dq.addLast(30);

        System.out.println(dq);

        dq.removeFirst();
        System.out.println(dq);

        dq.removeLast();
        System.out.println(dq);
    }
}