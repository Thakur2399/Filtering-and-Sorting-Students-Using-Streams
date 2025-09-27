import java.util.*;
import java.util.stream.*;

class Student {
    private String name;
    private int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
            new Student("Alice", 82),
            new Student("Bob", 67),
            new Student("Charlie", 91),
            new Student("Diana", 74),
            new Student("Ethan", 88)
        );

        System.out.println("Students scoring above 75%, sorted by marks:");

        students.stream()
                .filter(s -> s.getMarks() > 75)                                   // filter
                .sorted(Comparator.comparingInt(Student::getMarks))               // sort by marks
                .map(Student::getName)                                            // map to names only
                .forEach(System.out::println);                                    // display
    }
}