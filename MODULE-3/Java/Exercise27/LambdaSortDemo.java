package Exercise27;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Laptop {
    String brand;
    int ramSize;
    double price;

    public Laptop(String brand, int ram, double cost) {
        this.brand = brand;
        this.ramSize = ram;
        this.price = cost;
    }

    @Override
    public String toString() {
        return brand + " [RAM: " + ramSize + "GB, $" + price + "]";
    }
}

public class LambdaSortDemo {

    public static void main(String[] args) {
        // --- Sorting strings ---
        List<String> fruitBasket = new ArrayList<>();
        fruitBasket.add("Banana");
        fruitBasket.add("Apple");
        fruitBasket.add("Mango");
        fruitBasket.add("Grapes");
        fruitBasket.add("Pineapple");

        System.out.println("Original fruits: " + fruitBasket);

        // sort ascending (natural order) using lambda
        fruitBasket.sort((item1, item2) -> item1.compareTo(item2));
        System.out.println("Ascending: " + fruitBasket);

        // sort descending using lambda
        fruitBasket.sort((a, b) -> b.compareTo(a));
        System.out.println("Descending: " + fruitBasket);

        // sort by length
        fruitBasket.sort((x, y) -> Integer.compare(x.length(), y.length()));
        System.out.println("By length: " + fruitBasket);

        // --- Sorting custom objects ---
        List<Laptop> inventory = new ArrayList<>();
        inventory.add(new Laptop("Dell", 16, 899.99));
        inventory.add(new Laptop("Apple", 8, 1299.99));
        inventory.add(new Laptop("HP", 16, 749.50));
        inventory.add(new Laptop("Lenovo", 32, 1599.00));
        inventory.add(new Laptop("Acer", 8, 549.99));

        System.out.println("\nOriginal inventory:");
        inventory.forEach(System.out::println);

        // sort by price ascending using lambda
        inventory.sort((lap1, lap2) -> Double.compare(lap1.price, lap2.price));
        System.out.println("\nSorted by price (low to high):");
        inventory.forEach(System.out::println);

        // sort by RAM descending using Comparator.comparing
        inventory.sort(Comparator.comparingInt((Laptop lap) -> lap.ramSize).reversed());
        System.out.println("\nSorted by RAM (high to low):");
        inventory.forEach(System.out::println);

        // sort by brand name
        inventory.sort(Comparator.comparing(lap -> lap.brand));
        System.out.println("\nSorted by brand:");
        inventory.forEach(System.out::println);
    }
}
