public class Program2_SwapElements {
    public static void main(String[] args) {
        Integer[] intArray = {1, 2, 3, 4, 5};
        System.out.println("Before swap (Integer array):");
        printArray(intArray);
        swapElements(intArray, 1, 3);
        System.out.println("After swapping index 1 and 3:");
        printArray(intArray);
        
        System.out.println();
        
        String[] strArray = {"Apple", "Banana", "Cherry", "Date"};
        System.out.println("Before swap (String array):");
        printArray(strArray);
        swapElements(strArray, 0, 2);
        System.out.println("After swapping index 0 and 2:");
        printArray(strArray);
        
        System.out.println();
        
        Double[] doubleArray = {1.1, 2.2, 3.3, 4.4};
        System.out.println("Before swap (Double array):");
        printArray(doubleArray);
        swapElements(doubleArray, 0, 3);
        System.out.println("After swapping index 0 and 3:");
        printArray(doubleArray);
    }
    
    public static <T> void swapElements(T[] array, int index1, int index2) {
        if (index1 < 0 || index1 >= array.length || index2 < 0 || index2 >= array.length) {
            System.out.println("Invalid indices!");
            return;
        }
        
        T temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }
    
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
