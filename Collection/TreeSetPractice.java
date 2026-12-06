//TreeSet = it automatically sort elements in ascending order.
import java.util.TreeSet;

public class TreeSetPractice
{
    public static void main(String[] args) {
        
        TreeSet<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);  //20 appears only once.

        System.out.println(numbers);
    }
}