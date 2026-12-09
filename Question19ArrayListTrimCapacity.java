// Question 19: Write a Java program to trim the capacity of an array list the current list size.

import java.util.ArrayList;
import java.util.Arrays;

public class Question19ArrayListTrimCapacity {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        colors.ensureCapacity(20); // Reserve room for at least 20 elements.
        colors.trimToSize(); // Trim the backing storage to the current size.
        System.out.println("List size: " + colors.size());
    }
}
