import java.util.LinkedList;

public class LinkedListPractice {

    public static void main(String[] args) {

        LinkedList<Student> list = new LinkedList<>();

        // Add
        list.add(new Student(101, "Nikita", 85));
        list.add(new Student(102, "Rahul", 75));
        list.add(new Student(103, "Aman", 90));
        

        // Add at first
        list.addFirst(new Student(100, "Riya", 88));
        

        // Add at last
        list.addLast(new Student(104, "Neha", 92));

        // Display
        System.out.println("Students:");

        for (Student s : list) {
            System.out.println(s);
        }

        // Remove first
        list.removeFirst();

        // Remove last
        list.removeLast();

        // Display after remove
        System.out.println("\nAfter Remove:");

        for (Student s : list) {
            System.out.println(s);
        }
    }
}