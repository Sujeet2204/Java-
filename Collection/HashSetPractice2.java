import java.util.HashSet;
public class HashSetPractice2{
    public static void main(String[] args) {
        
        HashSet<String> names = new HashSet<>();

        names.add("Rahul");
        names.add("Amit");
        names.add("Suresh");
        names.add("Rahul");
        names.add("Rohit");

        System.out.println(names);

        System.out.println("Amit exist : "+names.contains("Amit"));
        names.remove("Suresh");
        System.out.println(names);
        System.out.println("Size :"+names.size());
    }
}