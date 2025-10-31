public class Program1_GenericBox {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>();
        stringBox.addItem("Hello, Generics!");
        System.out.println("String Box contains: " + stringBox.getItem());
        
        Box<Integer> integerBox = new Box<>();
        integerBox.addItem(42);
        System.out.println("Integer Box contains: " + integerBox.getItem());
    }
}

class Box<T> {
    private T item;
    
    public void addItem(T item) {
        this.item = item;
        System.out.println("Added item: " + item);
    }
    
    public T getItem() {
        return item;
    }
}
