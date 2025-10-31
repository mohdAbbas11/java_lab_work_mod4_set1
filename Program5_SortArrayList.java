import java.util.ArrayList;
import java.util.Collections;

public class Program5_SortArrayList {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Zebra");
        names.add("Apple");
        names.add("Mango");
        names.add("Banana");
        names.add("Cherry");
        names.add("Date");
        
        System.out.println("Original ArrayList:");
        System.out.println(names);
        System.out.println();
        
        Collections.sort(names);
        System.out.println("Sorted alphabetically (A-Z):");
        System.out.println(names);
        System.out.println();
        
        Collections.sort(names, Collections.reverseOrder());
        System.out.println("Sorted reverse alphabetically (Z-A):");
        System.out.println(names);
        System.out.println();
        
        Collections.sort(names);
        System.out.println("After sorting alphabetically:");
        System.out.println(names);
        
        Collections.reverse(names);
        System.out.println("After reversing:");
        System.out.println(names);
    }
}
