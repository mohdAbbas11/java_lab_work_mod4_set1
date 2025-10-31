import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Program6_CustomObjectSort {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Alice", 85));
        students.add(new Student("Bob", 92));
        students.add(new Student("Charlie", 78));
        students.add(new Student("David", 92));
        students.add(new Student("Eve", 88));
        
        System.out.println("Original list of students:");
        printStudents(students);
        System.out.println();
        
        Collections.sort(students, new MarksComparator());
        System.out.println("Sorted by marks (ascending):");
        printStudents(students);
        System.out.println();
        
        Collections.sort(students, new MarksComparator().reversed());
        System.out.println("Sorted by marks (descending):");
        printStudents(students);
        System.out.println();
        
        Collections.sort(students, new NameComparator());
        System.out.println("Sorted by name (alphabetically):");
        printStudents(students);
        System.out.println();
        
        students.sort((s1, s2) -> Integer.compare(s1.getMarks(), s2.getMarks()));
        System.out.println("Sorted by marks using lambda (ascending):");
        printStudents(students);
        System.out.println();
        
        students.sort(Comparator.comparing(Student::getName));
        System.out.println("Sorted by name using Comparator.comparing:");
        printStudents(students);
    }
    
    private static void printStudents(List<Student> students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}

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
        return "Student{name='" + name + "', marks=" + marks + "}";
    }
}

class MarksComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return Integer.compare(s1.getMarks(), s2.getMarks());
    }
}

class NameComparator implements Comparator<Student> {
    @Override
    public int compare(Student s1, Student s2) {
        return s1.getName().compareTo(s2.getName());
    }
}
