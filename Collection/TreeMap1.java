//TreeMap = stores in key-value pairs and sort automatically according their keys.
import java.util.TreeMap;

public class TreeMap1{
    public static void main(String[] args) {
        
        TreeMap<Integer,String> students = new TreeMap<>();

        students.put(103,"Rahul");
        students.put(101,"Amit");
        students.put(102,"Suresh");
    
        System.out.println(students); 
    }
}