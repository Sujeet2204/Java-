import java.util.LinkedList;
import java.util.Iterator;

public class IteratorPractice{
    public static void main(String[] args) {
        
        LinkedList<Integer> numbers = new LinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        System.out.println(numbers);
    
        Iterator<Integer> itr = numbers.iterator();//creates iterator for linkedlist.

        while(itr.hasNext()) //check whether next element available.
        {
            int num = itr.next();

            if(num==30)
            {
                itr.remove();
            }
        }
        System.out.println(numbers);
    }
}