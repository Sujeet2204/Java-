import java.util.HashMap;

public class HashMap2 {

    public static void main(String[] args) {
        HashMap<Integer,String> students = new HashMap<>();

        students.put(101,"Rahul");
        students.put(102,"Amit");
        students.put(103,"Suresh");

        System.out.println(students.get(102));            //get value using key.
        System.out.println(students.containsKey(101));    //check whether key exists.
        System.out.println(students.size());              //count key-value pairs.
        System.out.println(students.keySet());            //get all keys.
        System.out.println(students.values());            //get all values.
        students.remove(103);                             //remove key-value pair.
        System.out.println(students);                     
    }
}