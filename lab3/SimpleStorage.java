package lab3;

public class SimpleStorage<T> {

    private java.util.List<T> elements;

    public SimpleStorage() {
        elements = new java.util.ArrayList<>();
    }

    public void add(T item) {
        elements.add(item);
    }

    public T get(int index) {
        return elements.get(index);
    }

    public void printStorage() {
        System.out.println("Storage contains: " + elements);
    }
}