import java.util.ArrayList;

/**
 * StringArrayList 
 * add(), get() set() remove() size() contains() for-each()
 */
public class StringArrayList {
    public static void main(String[] args) {
        
        ArrayList<String> names = new ArrayList<>();

        //add()
        names.add("Sujeet");
        names.add("Swaraj");
        names.add("Atharv");
        names.add("Mayur");

        System.out.println("Names : "+names);
        
        //get()
        System.out.println("First Name : "+names.get(0));

        //set()
        names.set(3,"Vinayak");
        System.out.println("After set() "+names);

        //remove()
        names.remove(2);
        System.out.println("After remove() "+names);

        //size()
        System.out.println("Size : "+names.size());

        //contains()
        System.out.println("Contains Sujeet: "+names.contains("Sujeet"));

        //for-each
        
        for(String name : names)
        {
            System.out.println(name);
        }
    }
    
}