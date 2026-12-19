//java provide a Collections class with useful methods to work with lists.

import java.util.*;
/**
 * CollectionsUtility
 */
public class CollectionsUtility {
    public static void main(String[] args) {
        
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        System.out.println("Before sorting : "+numbers);
        Collections.sort(numbers);
        System.out.println("After sorting : "+numbers);
        
        System.out.println("Maximum number is : "+(Collections.max(numbers)));
        System.out.println("Minimum number is : "+(Collections.min(numbers)));

        Collections.reverse(numbers);
        System.out.println("Reverse number is : "+numbers);

        Collections.shuffle(numbers);
        System.out.println("Random number is "+numbers);

    }
}