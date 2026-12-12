import java.util.ArrayList;
import java.util.Collections;

class Student implements java.lang.Comparable<Student>
{
    int marks;
    String name;

    Student(String name,int marks) //constructor
    {
        this.marks = marks;
        this.name = name;
    }
    public int compareTo(Student s)
    {
        return this.marks - s.marks;
    }
}
public class Comparable2{
    public static void main(String[] args)
    {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul",80));
        students.add(new Student("Amit",60));
        students.add(new Student("Suresh",90));

        Collections.sort(students);

        for(Student s : students)
        {
            System.out.println(s.name+" "+s.marks);
        }

    }
}