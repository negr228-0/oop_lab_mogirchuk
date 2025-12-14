package lab3;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== SimpleStorage demo =====");
        SimpleStorage<Integer> intStorage = new SimpleStorage<>();
        intStorage.add(1);
        intStorage.add(2);
        intStorage.printStorage();

        SimpleStorage<String> strStorage = new SimpleStorage<>();
        strStorage.add("Lol");
        strStorage.add("Lol");
        strStorage.printStorage();

        System.out.println("===== Product list =====");
        java.util.List<Product> products = new java.util.ArrayList<>();

        products.add(new Product("A1", "Milk", 30));
        products.add(new Product("A2", "Bread", 25));
        products.add(new Product("A3", "Cheese", 120));
        products.add(new Product("A1", "Milk Premium", 40));
        products.add(new Product("A2", "Bread Bio", 35));

        System.out.println("===== Sorting =====");
        java.util.Collections.sort(products);
        System.out.println("\nSorted products:");
        for (Product p : products) {
            System.out.println(p);
        }

        System.out.println("===== HashSet uniqueness =====");
        java.util.Set<Product> set = new java.util.HashSet<>(products);
        System.out.println("\nHashSet (unique by article):");
        for (Product p : set) {
            System.out.println(p);
        }
    }
}