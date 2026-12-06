import java.util.LinkedList;
public class LinkedListPractice2{
    public static void main(String[] args) {
        LinkedList<Integer> numbers = new LinkedList<>();

        //add elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        System.out.println(numbers);

        //access elements
        System.out.println("First Element : "+numbers.getFirst());
        System.out.println("Last Element : "+numbers.getLast());
        numbers.get(1);
        
        //Remove elements
        numbers.removeFirst();
        numbers.removeLast();
        numbers.remove(1);
        System.out.println("Final List "+numbers);
    }
}