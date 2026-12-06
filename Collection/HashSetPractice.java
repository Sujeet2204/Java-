//HashSet - Does not guarantee insertion order.
//Order may vary

import java.util.HashSet;

public class HashSetPractice{
    public static void main(String[] args) {
        
        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(20); //notice: 20 appears only once.
        numbers.add(30);
        numbers.add(40);

        System.out.println(numbers);
        System.out.println(numbers.contains(20));
        System.out.println(numbers.size());
        numbers.remove(10);
        System.out.println(numbers);
    }
}