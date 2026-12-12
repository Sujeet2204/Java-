//HashMap : No Guaranteed order.
//LinkedHashMap : Maintains Insertion order.
//TreeMap : sort keys 
import java.util.LinkedHashMap;

public class LinkedHashMap1 {

    public static void main(String[] args) {
        
        LinkedHashMap<Integer,String> students = new LinkedHashMap<>();

        students.put(103,"Rahul");
        students.put(101,"Amit");
        students.put(102,"Suresh");

        System.out.println(students);

    }
}