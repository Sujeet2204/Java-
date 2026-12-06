import java.util.LinkedList;
public class LinkedListPractice5 {
    public static void main(String args[])
    {
        LinkedList<String> names = new LinkedList<>();

        names.add("sujeet");
        names.add("swaraj");
        names.add("atharva");
        names.add("shubhya");

        for(String name : names)
        {
            System.out.println(name);
        }
    }
}