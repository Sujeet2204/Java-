import java.util.TreeMap;

public class TreeMap2{
    public static void main(String[] args) {
        
        TreeMap<Integer,String> students = new TreeMap<>();

        students.put(50,"Java");
        students.put(10,"Python");
        students.put(40,"SQL");
        students.put(20,"HTML");
        students.put(30,"CSS");
        
        System.out.println(students);                   //print TreeMap 
        System.out.println(students.firstKey());        //print first key
        System.out.println(students.lastKey());         //print last key
        System.out.println(students.higherKey(20));     //print key higher than 20
        System.out.println(students.lowerKey(40));      //print key lower than 40
    }
}