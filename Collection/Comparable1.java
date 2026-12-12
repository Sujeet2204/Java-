//Comparable is an interface in java used to sort objects based on natural ordering
//eg = sorting student marks from lowest to highest.
//methods : Comparable = natural sorting.
//          compareTo() = Compares objects.
//          Collections.sort() = Sorts a List.

import java.util.ArrayList;
import java.util.Collections;

public class Comparable1 {

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);

        Collections.sort(numbers);
        System.out.println(numbers);
    }
}