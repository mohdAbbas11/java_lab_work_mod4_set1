import java.util.ArrayList;
import java.util.List;

public class Program4_ListOperations {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        
        System.out.println("a. Adding elements to the list:");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");
        fruits.add("Elderberry");
        System.out.println("List after adding elements: " + fruits);
        System.out.println();
        
        System.out.println("b. Removing elements:");
        
        fruits.remove("Cherry");
        System.out.println("After removing 'Cherry' by value: " + fruits);
        
        fruits.remove(1);
        System.out.println("After removing element at index 1: " + fruits);
        System.out.println();
        
        System.out.println("c. Replacing element at index 1:");
        fruits.set(1, "Grape");
        System.out.println("After replacing element at index 1 with 'Grape': " + fruits);
        System.out.println();
        
        System.out.println("d. Final list:");
        System.out.println("Current list: " + fruits);
        System.out.println("List size: " + fruits.size());
        
        System.out.println("\nAdditional operations:");
        System.out.println("Contains 'Apple': " + fruits.contains("Apple"));
        System.out.println("Index of 'Grape': " + fruits.indexOf("Grape"));
        System.out.println("Element at index 0: " + fruits.get(0));
    }
}
