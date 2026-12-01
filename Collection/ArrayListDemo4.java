/*
    #ArrayList is Dynamic size can be changed. but normal array can't.
    thats why we use ArrayList.
    1. create ArrayList.
    2. add() = put elements.
    3. get() = access element.
    4. set() = replace/update element.
    5. remove() = delete an element.
    6. size() = how many elements are there .
    7. contains() = check if exists.
    8. isEmpty() = check whether ArrayList contains zero element.
    9. clear() = Removes all elements from the ArrayList.
*/
import java.util.ArrayList;

public class ArrayListDemo4 {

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
        
        //remove()
        numbers.remove(1);
        System.out.println(numbers);

        //size()
        System.out.println(numbers.size());

        //contains()
        System.out.println(numbers.contains(30));

        //isEmpty()
        System.out.println(numbers.isEmpty()); //false because something inside.

        //clear() 
        numbers.clear();
        System.out.println(numbers);

        //indexOf()
        System.out.println(numbers.indexOf(10)); //ArrayList is empty due to clear() so it gives -1. means no element found.
    }
}