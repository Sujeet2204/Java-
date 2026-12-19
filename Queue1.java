//Queue follows FIFO 
import java.util.*;

public class Queue1
{
    public static void main(String[] args) {
        
        Queue<String> q = new LinkedList<>();

        q.add("Pune");
        q.add("Nahsik");
        q.add("Nagar");
    
        System.out.println(q);
        System.out.println(q.peek());

        q.poll();     //Remove first element.
        System.out.println(q);
    }
}