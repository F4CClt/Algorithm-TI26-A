import java.util.LinkedList;

public class SampleLinkedList {

    public static void main(String[] args) {
        LinkedList<String> students = new LinkedList<String>();

        students.addFirst("Gerard");
        students.add("Mikey");
        students.add("Ray");
        students.add("Frank");
        students.addLast("Bob");

        System.out.println("Take the first data:");
        System.out.println(students.getFirst());

        System.out.println("Take the last data:");
        System.out.println(students.getLast());

        System.out.println("Take data from index 2:");
        System.out.println(students.get(2));

        System.out.println("Total data:");
        System.out.println(students.size());

        System.out.println();
        System.out.println("Display all data:");
        for (String name : students) {
            System.out.println(name);
        }

        System.out.println();
        System.out.println("Remove data from index 3:");
        students.remove(3);

        System.out.println();
        System.out.println("Display all data after removing:");
        for (String name : students) {
            System.out.println(name);
        }

        System.out.println();
        System.out.println("Change data at index 3:");
        students.set(3, "Matt");

        System.out.println();
        System.out.println("Display all data after changing:");
        for (String name : students) {
            System.out.println(name);
        }

        System.out.println();
        System.out.println("Remove all data:");
        students.clear();

        System.out.print(students.size());
    }
}
