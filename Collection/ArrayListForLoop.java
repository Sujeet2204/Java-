import java.util.ArrayList;

/**
 * ArrayListForLoop 
 *      add() used to add elements 
 *      for loop for print elements
 */
public class ArrayListForLoop {
    public static void main(String[] args) {
        
        ArrayList<Integer> numbers = new ArrayList<>();

        //add()
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        for(int i =0;i<numbers.size();i++)
        {
            System.out.println(numbers.get(i));
        }
    }
    
}