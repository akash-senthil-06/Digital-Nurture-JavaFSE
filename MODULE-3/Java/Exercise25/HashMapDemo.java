package Exercise25;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {
        // create a HashMap mapping product codes to product names
        HashMap<Integer, String> productCatalog = new HashMap<>();

        // put some entries
        productCatalog.put(101, "Wireless Mouse");
        productCatalog.put(102, "Mechanical Keyboard");
        productCatalog.put(103, "USB Hub");
        productCatalog.put(104, "Webcam HD");
        productCatalog.put(105, "Noise Cancelling Headphones");

        System.out.println("Product Catalog: " + productCatalog);
        System.out.println("Total products: " + productCatalog.size());

        // get a value by key
        String productName = productCatalog.get(103);
        System.out.println("Product with code 103: " + productName);

        // check if a key exists
        boolean hasCode102 = productCatalog.containsKey(102);
        System.out.println("Has code 102? " + hasCode102);

        // check if a value exists
        boolean hasWebcam = productCatalog.containsValue("Webcam HD");
        System.out.println("Has Webcam HD? " + hasWebcam);

        // remove an entry
        productCatalog.remove(104);
        System.out.println("After removing 104: " + productCatalog);

        // replace a value
        productCatalog.replace(101, "Wireless Mouse RGB");
        System.out.println("After replacing 101: " + productCatalog);

        // iterate over entries using entrySet
        System.out.println("--- All Entries ---");
        for (Map.Entry<Integer, String> entry : productCatalog.entrySet()) {
            System.out.println("Code: " + entry.getKey() + " => " + entry.getValue());
        }

        // iterate over keys
        System.out.println("--- Keys Only ---");
        for (Integer code : productCatalog.keySet()) {
            System.out.println("Key: " + code);
        }

        // iterate over values
        System.out.println("--- Values Only ---");
        for (String name : productCatalog.values()) {
            System.out.println("Value: " + name);
        }
    }
}
