//LinkedHashSet = Maintain insertion order.
import java.util.LinkedHashSet;

public class LinkedHashSetPractice{
    public static void main(String[] args) {
        
        LinkedHashSet<Integer> numbers = new LinkedHashSet<>();


        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println(numbers);
    }
}

/*----------------------------------------------------------------
  |  HashSet                 vs              LinkedHashSet        |
  ----------------------------------------------------------------  
    1.No guaranteed order.    |    1. Maintains insertion order.
    2.Unique elements         |    2. Unique elements.
  */