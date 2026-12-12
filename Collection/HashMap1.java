//HashMap : A Hash stores a data in key-Value pairs.
//put() : adds a key-value pair.

import java.util.HashMap;

public class HashMap1{
    public static void main(String[] args) {
        
        HashMap<Integer,String> students = new HashMap<>();

        students.put(101,"Rahul");
        students.put(102,"Amit");
        students.put(103,"Suresh");
    
        System.out.println(students);
    }
}