//Traversing HashMap using entrySet()
import java.util.HashMap;

public class HashMap3 {

    public static void main(String[] args) {
        
        HashMap<Integer,String> students = new HashMap<>();

        students.put(101,"Rahul");
        students.put(102,"Amit");
        students.put(103,"Suresh");

        for(HashMap.Entry<Integer,String> entry : students.entrySet())
        {
            System.out.println(entry.getKey() + " = " +entry.getValue());
        }
    }
}