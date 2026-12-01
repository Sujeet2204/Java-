/*
    #ArrayList is Dynamic size can be changed. but normal array can't.
    thats why we use ArrayList.
    1. create ArrayList.
    2. add() = put elements.
    3. get() = access element.
    4. set() = replace/update element.
*/
import java.util.ArrayList;

public class ArrayListDemo2 {

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();  //create ArrayList that stores integer values.

        //add()
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        System.out.println(numbers);
        
        //get()
        System.out.println(numbers.get(0)); //10
        System.out.println(numbers.get(1)); //20
        System.out.println(numbers.get(2)); //30

        //set()
        numbers.set(1,50);
        System.out.println(numbers);
    }
}