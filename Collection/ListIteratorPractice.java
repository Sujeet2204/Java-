import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorPractice{
    public static void main(String[] args) {
        
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        ListIterator<Integer> itr = numbers.listIterator();

        System.out.println("Forward : ");
        while(itr.hasNext())
        {
            System.out.println(itr.next());
        }
        System.out.println("Backward:");
        while(itr.hasPrevious())
        {
            System.out.println(itr.previous());
        }

    }
}