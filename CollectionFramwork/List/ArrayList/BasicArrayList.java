
import java.util.ArrayList;
import java.util.List;

public class BasicArrayList {
    public static void main(String[] args) {

        // Create a collection of product names
        List<String> products = new ArrayList<>();

        // Add elements
        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");
        products.add("Mouse");

        // Display all products
        System.out.println(products);

        // Access an element by index
        System.out.println(products.get(0));

        // Update an element
        products.set(1, "Wireless Mouse");

        // Check whether a product exists
        System.out.println(products.contains("Laptop"));

        // Remove an element
        products.remove("Keyboard");

        // Display the number of elements
        System.out.println(products.size());

        // Iterate through the collection
        for (String product : products) {
            System.out.println(product);
        }
    }
}

//Funtion of Basic Array List
// add(value)	Append an element
// add(index, value)	Insert at an index
// get(index)	Retrieve an element
// set(index, value)	Replace an element
// remove(index)	Remove by index
// remove(Object)	Remove a matching value
// contains(value)	Check membership
// indexOf(value)	Find the first matching index
// clear()	Remove all elements



