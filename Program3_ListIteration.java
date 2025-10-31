import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class Program3_ListIteration {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);
        
        System.out.println("Original List: " + numbers);
        System.out.println();
        
        System.out.println("a. Using simple for loop:");
        for (int i = 0; i < numbers.size(); i++) {
            System.out.println("Element at index " + i + ": " + numbers.get(i));
        }
        System.out.println();
        
        System.out.println("b. Using enhanced for loop:");
        for (Integer num : numbers) {
            System.out.println("Element: " + num);
        }
        System.out.println();
        
        System.out.println("c. Using while loop with Iterator:");
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            Integer num = iterator.next();
            System.out.println("Element: " + num);
        }
    }
}
