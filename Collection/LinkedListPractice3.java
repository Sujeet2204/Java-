//LinkedList Traversal using for loop.

import java.util.LinkedList;

public class LinkedListPractice3{
    public static void main(String[] args) {
        LinkedList<Integer> numbers = new LinkedList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        for(int i=0;i<numbers.size();i++)
        {
            System.out.println(numbers.get(i));
        }
    }
}